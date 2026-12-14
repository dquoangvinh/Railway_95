package com.vti.entity.exercise2;

// Question 4: final class -> không class nào kế thừa được SecondaryStudent
public final class SecondaryStudent extends Student {
	public SecondaryStudent(int id, String name) {
		super(id, name);
	}
}
