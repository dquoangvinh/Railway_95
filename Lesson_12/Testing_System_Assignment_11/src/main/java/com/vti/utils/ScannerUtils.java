package com.vti.utils;

import java.util.Scanner;

// Exercise 6: ScannerUtils dùng làm template cho bài thi (nhập int, String, email, số điện thoại, password...)
public final class ScannerUtils {
	private static final Scanner SCANNER = new Scanner(System.in);
	private static final String EMAIL_REGEX = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$";
	private static final String PHONE_REGEX = "^0\\d{9,10}$";

	private ScannerUtils() {
	}

	public static int inputInt(String message) {
		while (true) {
			System.out.print(message);
			try {
				return Integer.parseInt(SCANNER.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Phải nhập số nguyên!");
			}
		}
	}

	public static int inputPositiveInt(String message) {
		while (true) {
			int value = inputInt(message);
			if (value > 0) {
				return value;
			}
			System.out.println("Phải nhập số > 0!");
		}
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

	public static String inputEmail(String message) {
		while (true) {
			String value = inputString(message);
			if (value.matches(EMAIL_REGEX)) {
				return value;
			}
			System.out.println("Email không đúng định dạng!");
		}
	}

	public static String inputPhoneNumber(String message) {
		while (true) {
			String value = inputString(message);
			if (value.matches(PHONE_REGEX)) {
				return value;
			}
			System.out.println("Số điện thoại phải bắt đầu bằng 0 và có 10 hoặc 11 chữ số!");
		}
	}

	// Password 6 - 12 ký tự, có ít nhất 1 chữ hoa
	public static String inputPassword(String message) {
		while (true) {
			String value = inputString(message);
			if (value.length() >= 6 && value.length() <= 12 && !value.equals(value.toLowerCase())) {
				return value;
			}
			System.out.println("Password phải dài 6 - 12 ký tự và có ít nhất 1 chữ hoa!");
		}
	}
}
