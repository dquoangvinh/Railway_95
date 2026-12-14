package com.vti.backend;

import java.math.BigInteger;

import com.vti.utils.ScannerUtils;

public class Exercise3 {
	private static final int SIZE = 8;

	// Question 1 (a): tam giác vuông góc dưới trái - dùng for
	public void patternA() {
		for (int row = 1; row <= SIZE; row++) {
			for (int column = 1; column <= row; column++) {
				System.out.print("# ");
			}
			System.out.println();
		}
	}

	// Question 1 (b): tam giác vuông góc trên trái - dùng while
	public void patternB() {
		int row = SIZE;
		while (row >= 1) {
			int column = 1;
			while (column <= row) {
				System.out.print("# ");
				column++;
			}
			System.out.println();
			row--;
		}
	}

	// Question 1 (c): tam giác vuông góc trên phải - dùng do while
	public void patternC() {
		int row = 0;
		do {
			int column = 0;
			do {
				System.out.print(column < row ? "  " : "# ");
				column++;
			} while (column < SIZE);
			System.out.println();
			row++;
		} while (row < SIZE);
	}

	// Question 1 (d): tam giác vuông góc dưới phải - dùng for
	public void patternD() {
		for (int row = 1; row <= SIZE; row++) {
			for (int column = 1; column <= SIZE; column++) {
				System.out.print(column <= SIZE - row ? "  " : "# ");
			}
			System.out.println();
		}
	}

	// Question 2
	public static BigInteger factorial(int n) {
		BigInteger result = BigInteger.ONE;
		for (int i = 2; i <= n; i++) {
			result = result.multiply(BigInteger.valueOf(i));
		}
		return result;
	}

	public void question2() {
		int n = ScannerUtils.inputIntInRange("Nhập n >= 0: ", 0, 10_000);
		System.out.println(n + "! = " + factorial(n));
	}
}
