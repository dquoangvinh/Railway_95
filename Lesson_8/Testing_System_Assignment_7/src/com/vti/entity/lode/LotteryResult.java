package com.vti.entity.lode;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Kết quả xổ số 1 ngày: 27 giải, giải đầu tiên (index 0) là giải đặc biệt
public class LotteryResult implements Serializable {
	private static final long serialVersionUID = 1L;

	public static final String[] PRIZE_NAMES = { "ĐB", "G1", "G2", "G3", "G4", "G5", "G6", "G7" };
	// Số lượng giải và số chữ số của từng loại giải (xổ số miền Bắc)
	public static final int[] PRIZE_AMOUNTS = { 1, 1, 2, 6, 4, 6, 3, 4 };
	public static final int[] PRIZE_DIGITS = { 5, 5, 5, 5, 4, 4, 3, 2 };

	private final LocalDate date;
	private final ArrayList<String> numbers;

	public LotteryResult(LocalDate date, List<String> numbers) {
		this.date = date;
		this.numbers = new ArrayList<>(numbers);
	}

	public LocalDate getDate() {
		return date;
	}

	public List<String> getNumbers() {
		return new ArrayList<>(numbers);
	}

	// Kết quả đề = 2 số cuối của giải đặc biệt
	public String getDe() {
		return lastTwoDigits(numbers.get(0));
	}

	// Kết quả lô = 2 số cuối của tất cả các giải -> đếm số lần (số nháy) con lô về
	public int countLo(String number) {
		int count = 0;
		for (String prize : numbers) {
			if (lastTwoDigits(prize).equals(number)) {
				count++;
			}
		}
		return count;
	}

	private static String lastTwoDigits(String prize) {
		return prize.substring(prize.length() - 2);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder("Kết quả ngày " + date + ":");
		int index = 0;
		for (int i = 0; i < PRIZE_NAMES.length; i++) {
			builder.append(System.lineSeparator()).append(String.format("  %-3s:", PRIZE_NAMES[i]));
			for (int j = 0; j < PRIZE_AMOUNTS[i]; j++) {
				builder.append(' ').append(numbers.get(index++));
			}
		}
		return builder.toString();
	}
}
