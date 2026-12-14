package com.vti.utils;

import java.util.Scanner;

public final class ScannerUtils {
	private static final Scanner SCANNER = new Scanner(System.in);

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
}
