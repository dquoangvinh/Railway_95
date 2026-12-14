package com.vti.frontend;

import java.util.Random;

import com.vti.backend.Exercise2;
import com.vti.backend.Exercise3;
import com.vti.utils.ScannerUtils;

public class Program {
	public static void main(String[] args) {
		Exercise2 exercise2 = new Exercise2();
		Exercise3 exercise3 = new Exercise3(new Random());
		while (true) {
			String code = ScannerUtils.inputString("\nNhập mã câu hỏi (2.1 - 2.7, 3.1), 0 để thoát: ").trim();
			switch (code) {
			case "0" -> {
				return;
			}
			case "2.1" -> exercise2.question1();
			case "2.2" -> exercise2.question2();
			case "2.3" -> exercise2.question3();
			case "2.4" -> exercise2.question4();
			case "2.5" -> exercise2.question5();
			case "2.6" -> exercise2.question6();
			case "2.7" -> exercise2.question7();
			case "3.1" -> exercise3.play();
			default -> System.out.println("Mã câu hỏi không hợp lệ!");
			}
		}
	}
}
