package com.vti.utils;

import java.util.Scanner;

/** Nhập dữ liệu từ bàn phím, dùng chung 1 Scanner cho cả chương trình. */
public final class ScannerUtils {
	private static final Scanner SCANNER = new Scanner(System.in);

	private ScannerUtils() {
	}

	public static String inputString(String message) {
		while (true) {
			System.out.print(message);
			String value = SCANNER.nextLine().trim();
			if (!value.isEmpty()) {
				return value;
			}
			System.out.println("Không được để trống!");
		}
	}

	public static int inputPositiveInt(String message) {
		while (true) {
			try {
				int value = Integer.parseInt(inputString(message));
				if (value > 0) {
					return value;
				}
				System.out.println("Phải nhập số > 0!");
			} catch (NumberFormatException e) {
				System.out.println("Phải nhập số nguyên!");
			}
		}
	}

	/** Nhập email tới khi đúng định dạng. */
	public static String inputEmail(String message) {
		while (true) {
			String email = inputString(message);
			if (Validator.isValidEmail(email)) {
				return email;
			}
			System.out.println("Email không đúng định dạng (VD: nguyen.vannam@vti.com.vn)!");
		}
	}

	/** Nhập password tới khi dài từ 6 tới 12 ký tự. */
	public static String inputPassword(String message) {
		while (true) {
			String password = inputString(message);
			if (Validator.isValidPassword(password)) {
				return password;
			}
			System.out.println("Password phải từ " + Validator.PASSWORD_MIN_LENGTH + " tới "
					+ Validator.PASSWORD_MAX_LENGTH + " ký tự!");
		}
	}
}
