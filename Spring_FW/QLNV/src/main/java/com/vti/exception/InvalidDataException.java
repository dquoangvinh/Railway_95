package com.vti.exception;

import java.util.Map;

/** Dữ liệu sai sau khi đối chiếu với database (trùng email, phòng ban không tồn tại...), trả về 400. */
public class InvalidDataException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	private final transient Map<String, String> errors;

	public InvalidDataException(Map<String, String> errors) {
		super("Dữ liệu không hợp lệ");
		this.errors = errors;
	}

	public Map<String, String> getErrors() {
		return errors;
	}
}
