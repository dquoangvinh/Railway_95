package com.vti.backend;

import com.vti.utils.ScannerUtils;

public class Exercise1 {
	public static final double CM_PER_INCH = 2.54;
	public static final int INCHES_PER_FOOT = 12;

	// Question 1
	public void question1() {
		double cm = ScannerUtils.inputDouble("Nhập số cm: ");
		double inch = cm / CM_PER_INCH;
		double foot = inch / INCHES_PER_FOOT;
		System.out.printf("%.2f cm = %.2f inch = %.2f foot%n", cm, inch, foot);
	}

	// Question 2: đề cho khoảng 0 - 68399 giây
	public static String toHourMinuteSecond(int totalSeconds) {
		return String.format("%02d:%02d:%02d", totalSeconds / 3600, totalSeconds % 3600 / 60, totalSeconds % 60);
	}

	public void question2() {
		int seconds = ScannerUtils.inputIntInRange("Nhập số giây (0 - 68399): ", 0, 68399);
		System.out.println(toHourMinuteSecond(seconds));
	}

	// Question 3
	public void question3() {
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		for (int i = 1; i <= 4; i++) {
			int number = ScannerUtils.inputInt("Nhập số thứ " + i + ": ");
			max = Math.max(max, number);
			min = Math.min(min, number);
		}
		System.out.println("Số lớn nhất là: " + max);
		System.out.println("Số nhỏ nhất là: " + min);
	}

	// Question 4
	public void question4() {
		int a = ScannerUtils.inputIntInRange("Nhập số tự nhiên a: ", 0, Integer.MAX_VALUE);
		int b = ScannerUtils.inputIntInRange("Nhập số tự nhiên b: ", 0, Integer.MAX_VALUE);
		int difference = a - b;
		System.out.println("Hiệu a - b = " + difference);
		if (difference > 0) {
			System.out.println("[Số thứ nhất lớn hơn số thứ hai]");
		} else if (difference < 0) {
			System.out.println("[Số thứ nhất nhỏ hơn số thứ hai]");
		} else {
			System.out.println("[Hai số bằng nhau]");
		}
	}

	// Question 5
	public void question5() {
		int a = ScannerUtils.inputIntInRange("Nhập số tự nhiên a: ", 0, Integer.MAX_VALUE);
		int b = ScannerUtils.inputIntInRange("Nhập số tự nhiên b (khác 0): ", 1, Integer.MAX_VALUE);
		System.out.println(a % b == 0 ? a + " chia hết cho " + b : a + " không chia hết cho " + b);
	}

	// Question 6
	public static String classify(double score) {
		if (score >= 9.0) {
			return "Loại xuất sắc";
		}
		if (score >= 8.0) {
			return "Loại giỏi";
		}
		if (score >= 7.0) {
			return "Loại khá";
		}
		if (score >= 6.0) {
			return "Loại trung bình khá";
		}
		if (score >= 5.0) {
			return "Loại trung bình";
		}
		return "Loại kém";
	}

	public void question6() {
		double math = inputScore("Nhập điểm toán: ");
		double physics = inputScore("Nhập điểm lý: ");
		double chemistry = inputScore("Nhập điểm hóa: ");
		double average = (math * 2 + physics + chemistry) / 4;
		System.out.printf("Điểm trung bình: %.2f - Học lực: %s%n", average, classify(average));
	}

	private static double inputScore(String message) {
		while (true) {
			double score = ScannerUtils.inputDouble(message);
			if (score >= 0 && score <= 10) {
				return score;
			}
			System.out.println("Điểm phải từ 0 tới 10!");
		}
	}
}
