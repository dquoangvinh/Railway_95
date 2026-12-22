package com.vti.exception;

/** Không tìm thấy bản ghi theo id trên URL, trả về 404. */
public class NotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public NotFoundException(String message) {
		super(message);
	}
}
