package com.vti.backend;

import java.util.ArrayList;
import java.util.List;

import com.vti.utils.ScannerUtils;

// Exercise 2: String
public class Exercise2 {
	public static final String USERNAME = "admin";
	public static final String PASSWORD = "123456";

	// Question 1: in ra họ, tên dưới dạng viết hoa
	public void question1() {
		String[] words = ScannerUtils.inputString("Nhập họ tên: ").trim().split("\\s+");
		System.out.println("Họ: " + words[0].toUpperCase());
		System.out.println("Tên: " + words[words.length - 1].toUpperCase());
	}

	// Question 2
	public static List<Integer> positionsOf(String text, char character) {
		List<Integer> positions = new ArrayList<>();
		for (int i = 0; i < text.length(); i++) {
			if (text.charAt(i) == character) {
				positions.add(i);
			}
		}
		return positions;
	}

	public void question2() {
		List<Integer> positions = positionsOf(ScannerUtils.inputString("Nhập xâu: "), 'a');
		System.out.println("Các vị trí (index) của 'a': " + positions + ", tổng số lần xuất hiện: " + positions.size());
	}

	// Question 3
	public void question3() {
		String s = ScannerUtils.inputString("Nhập xâu s: ");
		char x = inputChar("Nhập ký tự x: ");
		char y = inputChar("Nhập ký tự y: ");
		System.out.println("Kết quả: " + s.replace(x, y));
	}

	// Question 4
	public void question4() {
		String text = ScannerUtils.inputString("Nhập xâu: ");
		System.out.println("Đảo ngược: " + new StringBuilder(text).reverse());
	}

	// Question 5
	public static int[] countDigits(String text) {
		int[] counts = new int[10];
		for (char character : text.toCharArray()) {
			if (character >= '0' && character <= '9') {
				counts[character - '0']++;
			}
		}
		return counts;
	}

	public void question5() {
		int[] counts = countDigits(ScannerUtils.inputString("Nhập xâu: "));
		for (int digit = 0; digit <= 9; digit++) {
			System.out.println("Số chữ số '" + digit + "': " + counts[digit]);
		}
	}

	// Question 6: mỗi phần tử là 1 từ (bỏ dấu gạch "–" vì không phải là từ)
	public static String[] toWords(String text) {
		List<String> words = new ArrayList<>();
		for (String token : text.trim().split("\\s+")) {
			if (token.chars().anyMatch(Character::isLetterOrDigit)) {
				words.add(token);
			}
		}
		return words.toArray(new String[0]);
	}

	public void question6() {
		String[] words = toWords("Java – Nơi trí tưởng tượng bay xa");
		for (int i = 0; i < words.length; i++) {
			System.out.println("a[" + i + "] = " + words[i]);
		}
	}

	// Question 7: đăng nhập tới khi nào đúng username và password thì thôi
	public void question7() {
		while (true) {
			String username = ScannerUtils.inputString("Username: ");
			String password = ScannerUtils.inputString("Password: ");
			if (USERNAME.equals(username) && PASSWORD.equals(password)) {
				System.out.println("Đăng nhập thành công!");
				return;
			}
			System.out.println("Sai username hoặc password, mời đăng nhập lại!");
		}
	}

	private static char inputChar(String message) {
		while (true) {
			String value = ScannerUtils.inputString(message);
			if (value.length() == 1) {
				return value.charAt(0);
			}
			System.out.println("Phải nhập đúng 1 ký tự!");
		}
	}
}
