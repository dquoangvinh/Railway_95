package com.vti.frontend;

import com.vti.backend.Exercise1;

// Question 5, 6, 7 đếm số Student nên chạy riêng ở Program1Question5To7
public class Program1 {
	public static void main(String[] args) {
		Exercise1 exercise1 = new Exercise1();
		System.out.println("=== Question 1, 2, 4 ===");
		exercise1.question1();
		System.out.println("=== Question 3 ===");
		exercise1.question3();
		System.out.println("=== Question 8 ===");
		exercise1.question8();
		System.out.println("=== Question 9 ===");
		exercise1.question9();
	}
}
