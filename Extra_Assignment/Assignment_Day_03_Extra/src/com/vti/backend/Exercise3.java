package com.vti.backend;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.vti.utils.ScannerUtils;

// Exercise 3: chương trình quay xổ số
public class Exercise3 {
	public static final String[] PRIZE_NAMES = { "ĐB", "G1", "G2", "G3", "G4", "G5", "G6", "G7" };
	public static final int[] PRIZE_AMOUNTS = { 1, 1, 2, 6, 4, 6, 3, 4 }; // 27 giải (xổ số miền Bắc)
	public static final int[] PRIZE_DIGITS = { 5, 5, 5, 5, 4, 4, 3, 2 };
	public static final int DE_RATE = 70;
	public static final int LO_POINT_PRICE = 23;
	public static final int LO_RATE = 80;

	private final Random random;

	public Exercise3(Random random) {
		this.random = random;
	}

	public List<String> spin() {
		List<String> results = new ArrayList<>();
		for (int i = 0; i < PRIZE_AMOUNTS.length; i++) {
			for (int j = 0; j < PRIZE_AMOUNTS[i]; j++) {
				int digits = PRIZE_DIGITS[i];
				results.add(String.format("%0" + digits + "d", random.nextInt((int) Math.pow(10, digits))));
			}
		}
		return results;
	}

	// Kết quả đề = 2 số cuối của giải đặc biệt
	public static String de(List<String> results) {
		String special = results.get(0);
		return special.substring(special.length() - 2);
	}

	// Số lần (số nháy) con lô về = số giải có 2 số cuối trùng với con lô
	public static int countLo(List<String> results, String number) {
		int count = 0;
		for (String result : results) {
			if (result.endsWith(number)) {
				count++;
			}
		}
		return count;
	}

	// Trúng đề: tiền thắng = tiền cược * 70
	public static long deWin(List<String> results, String number, long bet) {
		return de(results).equals(number) ? bet * DE_RATE : 0;
	}

	// Trúng lô: tiền thắng = (tiền cược / 23) * 80 * số lần giải về
	public static long loWin(List<String> results, String number, long bet) {
		return bet * LO_RATE * countLo(results, number) / LO_POINT_PRICE;
	}

	public void play() {
		System.out.println("=== QUAY XỔ SỐ ===");
		String type = inputType();
		String number = inputNumber();
		long bet = inputBet();
		List<String> results = spin();
		printResults(results);
		long win = type.equals("1") ? deWin(results, number, bet) : loWin(results, number, bet);
		if (type.equals("1")) {
			System.out.println("Kết quả đề: " + de(results));
		} else {
			System.out.println("Con lô " + number + " về " + countLo(results, number) + " nháy");
		}
		System.out.println(win > 0 ? "Chúc mừng! Bạn thắng " + win : "Rất tiếc, bạn không trúng.");
	}

	public static void printResults(List<String> results) {
		int index = 0;
		for (int i = 0; i < PRIZE_NAMES.length; i++) {
			StringBuilder line = new StringBuilder(String.format("%-3s:", PRIZE_NAMES[i]));
			for (int j = 0; j < PRIZE_AMOUNTS[i]; j++) {
				line.append(' ').append(results.get(index++));
			}
			System.out.println(line);
		}
	}

	private static String inputType() {
		while (true) {
			String type = ScannerUtils.inputString("Chơi đề (1) hay lô (2): ").trim();
			if (type.equals("1") || type.equals("2")) {
				return type;
			}
			System.out.println("Chỉ được chọn 1 hoặc 2!");
		}
	}

	private static String inputNumber() {
		while (true) {
			String number = ScannerUtils.inputString("Nhập số muốn chơi (00 - 99): ").trim();
			if (number.matches("\\d{2}")) {
				return number;
			}
			System.out.println("Phải nhập đúng 2 chữ số!");
		}
	}

	private static long inputBet() {
		while (true) {
			long bet = ScannerUtils.inputLong("Nhập tiền cược: ");
			if (bet > 0) {
				return bet;
			}
			System.out.println("Tiền cược phải > 0!");
		}
	}
}
