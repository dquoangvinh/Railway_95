package com.vti.entity.exercise1;

// Question 3: static method thay thế cho class Math
public class MyMath {
	private MyMath() {
	}

	public static int max(int a, int b) {
		return a > b ? a : b;
	}

	public static int min(int a, int b) {
		return a < b ? a : b;
	}

	public static int sum(int a, int b) {
		return a + b;
	}
}
