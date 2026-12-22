package com.vti.controller;

import java.security.Principal;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vti.config.security.JwtService;
import com.vti.dto.LoginInfoDto;
import com.vti.dto.TokenDto;
import com.vti.form.LoginForm;
import com.vti.service.IAccountService;

import jakarta.validation.Valid;

/** Day 7 - Question 2 và 3. */
@RestController
@RequestMapping("/api/v1/login")
public class LoginController {
	private final IAccountService accountService;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	public LoginController(IAccountService accountService, AuthenticationManager authenticationManager,
			JwtService jwtService) {
		this.accountService = accountService;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}

	/** Trả về thông tin của người đang đăng nhập (Basic hoặc JWT). */
	@GetMapping
	public LoginInfoDto getLoginInfo(Principal principal) {
		return accountService.getLoginInfo(principal.getName());
	}

	/** Gửi username, password 1 lần để lấy token. Các request sau gửi header Authorization: Bearer token. */
	@PostMapping
	public TokenDto login(@Valid @RequestBody LoginForm form) {
		Authentication authentication = authenticationManager.authenticate(
				UsernamePasswordAuthenticationToken.unauthenticated(form.getUsername(), form.getPassword()));
		return new TokenDto(jwtService.createToken(authentication.getName()), "Bearer",
				jwtService.getExpiration().toSeconds());
	}
}
