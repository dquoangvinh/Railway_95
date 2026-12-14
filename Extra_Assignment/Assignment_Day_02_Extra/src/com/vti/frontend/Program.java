package com.vti.frontend;

import com.vti.backend.Exercise1;
import com.vti.backend.Exercise2;
import com.vti.backend.Exercise3;
import com.vti.backend.Exercise4;
import com.vti.utils.ScannerUtils;

public class Program {
	public static void main(String[] args) {
		Exercise1 exercise1 = new Exercise1();
		Exercise2 exercise2 = new Exercise2();
		Exercise3 exercise3 = new Exercise3();
		Exercise4 exercise4 = new Exercise4();
		while (true) {
			System.out.println("\nNhập mã câu hỏi, ví dụ 1.3 = Exercise 1 Question 3 (2.18 dùng cho cả Question 18, 19), 0 để thoát");
			String code = ScannerUtils.inputString("Mã câu hỏi: ").trim();
			switch (code) {
			case "0" -> {
				return;
			}
			case "1.1" -> exercise1.question1();
			case "1.2" -> exercise1.question2();
			case "1.3" -> exercise1.question3();
			case "1.4" -> exercise1.question4();
			case "1.5" -> exercise1.question5();
			case "1.6" -> exercise1.question6();
			case "2.1" -> exercise2.question1();
			case "2.2" -> exercise2.question2();
			case "2.3" -> exercise2.question3();
			case "2.4" -> exercise2.question4();
			case "2.5" -> exercise2.question5();
			case "2.6" -> exercise2.question6();
			case "2.7" -> exercise2.question7();
			case "2.8" -> exercise2.question8();
			case "2.9" -> exercise2.question9();
			case "2.10" -> exercise2.question10();
			case "2.11" -> exercise2.question11();
			case "2.12" -> exercise2.question12();
			case "2.13" -> exercise2.question13();
			case "2.14" -> exercise2.question14();
			case "2.15" -> exercise2.question15();
			case "2.16" -> exercise2.question16();
			case "2.17" -> exercise2.question17();
			case "2.18", "2.19" -> exercise2.question18And19();
			case "2.20" -> exercise2.question20();
			case "2.21" -> exercise2.question21();
			case "3.1" -> {
				exercise3.patternA();
				exercise3.patternB();
				exercise3.patternC();
				exercise3.patternD();
			}
			case "3.2" -> exercise3.question2();
			case "4.1" -> exercise4.question1();
			case "4.2" -> exercise4.question2();
			case "4.3" -> exercise4.question3();
			case "4.4" -> exercise4.question4();
			case "4.5" -> exercise4.question5();
			default -> System.out.println("Mã câu hỏi không hợp lệ!");
			}
		}
	}
}
