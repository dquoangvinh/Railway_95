package com.vti.utils;

/** Kiểm tra dữ liệu người dùng nhập vào. */
public final class Validator {
	// Ví dụ hợp lệ: nguyen.vannam@vti.com.vn
	private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";
	public static final int PASSWORD_MIN_LENGTH = 6;
	public static final int PASSWORD_MAX_LENGTH = 12;

	private Validator() {
	}

	public static boolean isValidEmail(String email) {
		return email != null && email.matches(EMAIL_REGEX);
	}

	public static boolean isValidPassword(String password) {
		return password != null && password.length() >= PASSWORD_MIN_LENGTH
				&& password.length() <= PASSWORD_MAX_LENGTH;
	}
}
