package com.vti.entity.exercise2;

// Exercise 2 - Question 1: final variable
public class MyMath {
	public static final float PI = 3.14f;

	private MyMath() {
	}

	public static float sum(int a) {
		// PI = 3.15f; -> lỗi compile: "The final field MyMath.PI cannot be assigned"
		// final variable chỉ được gán giá trị 1 lần nên không thể đổi PI thành 3.15
		return a + PI;
	}
}
