package com.vti.entity.generic;

// Exercise 4 - Question 2: N phải extends Number
public class MyNumber<N extends Number> {
	private final N number;

	public MyNumber(N number) {
		this.number = number;
	}

	public N getNumber() {
		return number;
	}

	@Override
	public String toString() {
		return "MyNumber [" + number + "]";
	}
}
