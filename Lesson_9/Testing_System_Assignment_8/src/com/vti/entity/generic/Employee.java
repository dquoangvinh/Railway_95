package com.vti.entity.generic;

import java.util.Arrays;

// Exercise 3 - Question 5: salaries có thể là int, long, float, double
public class Employee<E extends Number> {
	private final int id;
	private final String name;
	private final E[] salaries;

	public Employee(int id, String name, E[] salaries) {
		this.id = id;
		this.name = name;
		this.salaries = salaries;
	}

	public void printInfo() {
		System.out.println("Employee [id=" + id + ", name=" + name + ", salaries=" + Arrays.toString(salaries) + "]");
	}

	public void printLastSalary() {
		if (salaries.length == 0) {
			System.out.println(name + " chưa có tháng lương nào");
			return;
		}
		System.out.println("Lương tháng cuối cùng của " + name + ": " + salaries[salaries.length - 1]);
	}
}
