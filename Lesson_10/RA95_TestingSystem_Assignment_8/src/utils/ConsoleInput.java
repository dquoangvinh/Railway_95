package utils;

import java.time.LocalDate;
import java.util.Scanner;

// Đọc dữ liệu từ bàn phím, dùng chung 1 Scanner cho cả chương trình
public final class ConsoleInput {
	private static final Scanner SCANNER = new Scanner(System.in);

	private ConsoleInput() {
	}

	public static String inputString(String message) {
		System.out.print(message);
		return SCANNER.nextLine().trim();
	}

	public static String inputNotBlank(String message) {
		while (true) {
			String value = inputString(message);
			if (Validator.isNotBlank(value)) {
				return value;
			}
			System.out.println("Không được để trống!");
		}
	}

	public static int inputInt(String message) {
		while (true) {
			try {
				return Integer.parseInt(inputString(message));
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

	public static LocalDate inputDate(String message) {
		while (true) {
			LocalDate date = Validator.parseDate(inputString(message));
			if (date != null) {
				return date;
			}
			System.out.println("Sai định dạng ngày, phải là dd/MM/yyyy!");
		}
	}

	// Cho phép bỏ trống (trả về null)
	public static LocalDate inputOptionalDate(String message) {
		while (true) {
			String value = inputString(message);
			if (value.isEmpty()) {
				return null;
			}
			LocalDate date = Validator.parseDate(value);
			if (date != null) {
				return date;
			}
			System.out.println("Sai định dạng ngày, phải là dd/MM/yyyy (hoặc bỏ trống)!");
		}
	}
}
