package com.vti.utils;

import java.util.Scanner;

// Question 7, Question 8: class chuyên nhập dữ liệu từ bàn phím
public class ScannerUtils {
	// Dùng chung 1 Scanner cho cả chương trình (tạo nhiều Scanner(System.in) dễ bị mất dữ liệu nhập)
	private static final Scanner SCANNER = new Scanner(System.in);

	// Question 7
	public int inputInt(String errorMessage) {
		while (true) {
			try {
				return Integer.parseInt(SCANNER.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println(errorMessage);
			}
		}
	}

	// Question 8
	public float inputFloat(String errorMessage) {
		while (true) {
			try {
				return Float.parseFloat(SCANNER.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println(errorMessage);
			}
		}
	}

	public double inputDouble(String errorMessage) {
		while (true) {
			try {
				return Double.parseDouble(SCANNER.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println(errorMessage);
			}
		}
	}

	// inputString không cần handling exception
	public String inputString() {
		return SCANNER.nextLine().trim();
	}
}
