package com.vti.backend;

import java.util.ArrayList;

import com.vti.entity.generic.MyMath;
import com.vti.entity.generic.MyNumber;
import com.vti.entity.generic.Salary;

// Exercise 4: Wildcard (Generic)
public class Exercise4 {

	// Question 1, 2
	public void question1And2() {
		new Salary<>(1500).printSalary();
		new Salary<>(1500.5).printSalary();
		// new Salary<>("1500"); -> lỗi compile vì String không extends Number
		System.out.println(new MyNumber<>(10L));
		System.out.println(new MyNumber<>(3.14f));
	}

	// Question 3
	public <T extends Number & Comparable<T>> T max(T a, T b) {
		return a.compareTo(b) >= 0 ? a : b;
	}

	public void question3() {
		System.out.println("max(3, 7) = " + max(3, 7));
		System.out.println("max(10L, 2L) = " + max(10L, 2L));
		System.out.println("max(1.5f, 1.25f) = " + max(1.5f, 1.25f));
		System.out.println("max(2.75, 2.5) = " + max(2.75, 2.5));
	}

	// Question 4
	public void question4() {
		MyMath<Integer> intMath = new MyMath<>();
		System.out.println("Tổng 2 số int: " + intMath.sum(1, 2));
		System.out.println("Tổng 3 số int: " + intMath.sum(1, 2, 3));
		System.out.println("Tổng 4 số int: " + intMath.sum(1, 2, 3, 4));
		System.out.println("Hiệu 10 - 4: " + intMath.subtract(10, 4));
		System.out.println("2 mũ 10: " + intMath.power(2, 10));
		MyMath<Long> longMath = new MyMath<>();
		System.out.println("Tổng 2 số long: " + longMath.sum(10_000_000_000L, 1L));
		MyMath<Double> doubleMath = new MyMath<>();
		System.out.println("Tổng 3 số double: " + doubleMath.sum(1.5, 2.5, 3.0));
		System.out.println("1.5 mũ 2: " + doubleMath.power(1.5, 2.0));
	}

	// Question 5
	public void question5() {
		ArrayList<Object> listWildcards = new ArrayList<>();
		listWildcards.add("Nguyễn Văn Nam");
		listWildcards.add(30);
		listWildcards.add("Hà đông, Hà nội");
		for (Object element : listWildcards) {
			System.out.println(element + " (" + element.getClass().getSimpleName() + ")");
		}
	}
}
