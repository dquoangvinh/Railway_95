package com.vti.config.security;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.web.filter.OncePerRequestFilter;

import com.vti.exception.InvalidTokenException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** Đọc header "Authorization: Bearer token" ở mỗi request. Không có token thì để Basic Authentication xử lý. */
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	private static final String PREFIX = "Bearer ";

	private final JwtService jwtService;
	private final UserDetailsService userDetailsService;
	private final AuthenticationEntryPoint entryPoint;

	public JwtAuthenticationFilter(JwtService jwtService, UserDetailsService userDetailsService,
			AuthenticationEntryPoint entryPoint) {
		this.jwtService = jwtService;
		this.userDetailsService = userDetailsService;
		this.entryPoint = entryPoint;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		String header = request.getHeader(HttpHeaders.AUTHORIZATION);
		if (header != null && header.startsWith(PREFIX)) {
			try {
				authenticate(header.substring(PREFIX.length()));
			} catch (AuthenticationException e) {
				entryPoint.commence(request, response, e);
				return;
			}
		}
		chain.doFilter(request, response);
	}

	/** Đọc lại account từ database, nên account bị xóa hoặc đổi role có hiệu lực ngay dù token còn hạn. */
	private void authenticate(String token) {
		UserDetails user;
		try {
			user = userDetailsService.loadUserByUsername(jwtService.getUsername(token));
		} catch (UsernameNotFoundException e) {
			throw new InvalidTokenException("Tài khoản của token này không còn tồn tại");
		}
		SecurityContext context = SecurityContextHolder.createEmptyContext();
		context.setAuthentication(
				UsernamePasswordAuthenticationToken.authenticated(user, null, user.getAuthorities()));
		SecurityContextHolder.setContext(context);
	}
}
