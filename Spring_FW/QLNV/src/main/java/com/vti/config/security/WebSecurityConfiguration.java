package com.vti.config.security;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import jakarta.servlet.DispatcherType;

@Configuration
public class WebSecurityConfiguration {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtService jwtService,
			UserDetailsService userDetailsService,
			@Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver) throws Exception {
		// Lỗi 401, 403 xảy ra ở filter, trước controller. Chuyển sang GlobalExceptionHandler để cùng định dạng.
		AuthenticationEntryPoint entryPoint = (request, response, e) -> resolver.resolveException(request, response,
				null, e);
		AccessDeniedHandler accessDeniedHandler = (request, response, e) -> resolver.resolveException(request,
				response, null, e);

		return http
				// API không dùng cookie/session nên không cần CSRF token
				.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth
						.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
						.requestMatchers("/api/v1/hello/**").permitAll()
						.requestMatchers(HttpMethod.POST, "/api/v1/login").permitAll()
						.requestMatchers(HttpMethod.POST, "/api/v1/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.PUT, "/api/v1/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.DELETE, "/api/v1/**").hasRole("ADMIN")
						.anyRequest().authenticated())
				.httpBasic(basic -> basic.authenticationEntryPoint(entryPoint))
				.exceptionHandling(e -> e.authenticationEntryPoint(entryPoint)
						.accessDeniedHandler(accessDeniedHandler))
				.addFilterBefore(new JwtAuthenticationFilter(jwtService, userDetailsService, entryPoint),
						BasicAuthenticationFilter.class)
				.build();
	}
}
