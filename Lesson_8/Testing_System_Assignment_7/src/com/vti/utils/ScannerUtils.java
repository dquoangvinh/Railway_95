package com.vti.utils;

import java.util.Scanner;

// Exercise 1 - Question 9: các method của ScannerUtils (Assignment 6) đổi thành static
public class ScannerUtils {
	private static final Scanner SCANNER = new Scanner(System.in);

	private ScannerUtils() {
	}

	public static int inputInt(String errorMessage) {
		while (true) {
			try {
				return Integer.parseInt(SCANNER.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.print(errorMessage);
			}
		}
	}

	public static float inputFloat(String errorMessage) {
		while (true) {
			try {
				return Float.parseFloat(SCANNER.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.print(errorMessage);
			}
		}
	}

	public static double inputDouble(String errorMessage) {
		while (true) {
			try {
				return Double.parseDouble(SCANNER.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.print(errorMessage);
			}
		}
	}

	public static String inputString() {
		return SCANNER.nextLine().trim();
	}
}
