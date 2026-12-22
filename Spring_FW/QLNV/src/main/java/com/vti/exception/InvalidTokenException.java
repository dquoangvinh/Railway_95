package com.vti.exception;

import org.springframework.security.core.AuthenticationException;

/** JWT sai chữ ký, hết hạn hoặc của tài khoản đã bị xóa, trả về 401. */
public class InvalidTokenException extends AuthenticationException {
	private static final long serialVersionUID = 1L;

	public InvalidTokenException(String message) {
		super(message);
	}
}
