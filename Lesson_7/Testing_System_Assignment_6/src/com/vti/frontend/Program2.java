package com.vti.frontend;

import com.vti.backend.Exercise2;
import com.vti.utils.ScannerUtils;

public class Program2 {
	public static void main(String[] args) {
		Exercise2 exercise2 = new Exercise2();
		ScannerUtils scannerUtils = new ScannerUtils();
		while (true) {
			System.out.println("\n=== EXERCISE 2 - EXCEPTION ===");
			System.out.println("1. Question 1, 2: divide");
			System.out.println("2. Question 3: array index");
			System.out.println("3. Question 4: getIndex");
			System.out.println("4. Question 5: inputAge");
			System.out.println("5. Question 6: inputAge (nhập lại tới khi đúng)");
			System.out.println("6. Question 7, 8: ScannerUtils");
			System.out.println("7. Question 9: Department, Position");
			System.out.println("8. Question 10: Group");
			System.out.println("9. Question 11, 12: Account");
			System.out.println("0. Exit");
			System.out.print("Please choose: ");
			int choose = scannerUtils.inputInt("Phải nhập số, mời chọn lại: ");
			switch (choose) {
			case 1 -> exercise2.question1And2();
			case 2 -> exercise2.question3();
			case 3 -> {
				exercise2.getIndex(1);
				exercise2.getIndex(10);
			}
			case 4 -> System.out.println("Tuổi: " + exercise2.inputAge());
			case 5 -> System.out.println("Tuổi: " + exercise2.inputAgeUntilValid());
			case 6 -> exercise2.question7And8();
			case 7 -> exercise2.question9();
			case 8 -> exercise2.question10();
			case 9 -> exercise2.question11And12();
			case 0 -> {
				System.out.println("Goodbye!");
				return;
			}
			default -> System.out.println("Chỉ được chọn từ 0 tới 9!");
			}
		}
	}
}
