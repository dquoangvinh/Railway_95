package com.vti.utils;

import java.util.Scanner;

public final class ScannerUtils {
	private static final Scanner SCANNER = new Scanner(System.in);

	private ScannerUtils() {
	}

	public static String inputString(String message) {
		System.out.print(message);
		return SCANNER.nextLine();
	}

	public static int inputInt(String message) {
		while (true) {
			try {
				return Integer.parseInt(inputString(message).trim());
			} catch (NumberFormatException e) {
				System.out.println("Phải nhập số nguyên!");
			}
		}
	}

	public static long inputLong(String message) {
		while (true) {
			try {
				return Long.parseLong(inputString(message).trim());
			} catch (NumberFormatException e) {
				System.out.println("Phải nhập số nguyên!");
			}
		}
	}

	public static int inputIntInRange(String message, int min, int max) {
		while (true) {
			int value = inputInt(message);
			if (value >= min && value <= max) {
				return value;
			}
			System.out.println("Phải nhập số từ " + min + " tới " + max + "!");
		}
	}

	public static double inputDouble(String message) {
		while (true) {
			try {
				return Double.parseDouble(inputString(message).trim());
			} catch (NumberFormatException e) {
				System.out.println("Phải nhập số thực!");
			}
		}
	}

	public static double[] inputDoubleArray(String name) {
		int n = inputIntInRange("Nhập số phần tử của dãy " + name + ": ", 1, 1000);
		double[] array = new double[n];
		for (int i = 0; i < n; i++) {
			array[i] = inputDouble(name + "[" + i + "] = ");
		}
		return array;
	}
}
