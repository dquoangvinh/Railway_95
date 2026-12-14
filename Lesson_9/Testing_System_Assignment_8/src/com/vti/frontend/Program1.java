package com.vti.frontend;

import com.vti.backend.Exercise1;

public class Program1 {
	public static void main(String[] args) {
		Exercise1 exercise = new Exercise1();
		System.out.println("=== Question 1: List ===");
		exercise.question1();
		System.out.println("=== Question 2: Stack & Queue ===");
		exercise.question2();
		System.out.println("=== Question 3: Set ===");
		exercise.question3();
		exercise.question4();
		exercise.question5();
		System.out.println("=== Question 6, 7: Map ===");
		exercise.question6And7();
	}
}
