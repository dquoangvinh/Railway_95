package com.vti.entity.generic;

// Exercise 4 - Question 1: N phải extends Number
public class Salary<N extends Number> {
	private final N salary;

	public Salary(N salary) {
		this.salary = salary;
	}

	public void printSalary() {
		System.out.println("Salary hiện tại: " + salary);
	}
}
