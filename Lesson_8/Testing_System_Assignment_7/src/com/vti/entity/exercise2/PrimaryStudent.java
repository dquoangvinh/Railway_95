package com.vti.entity.exercise2;

// Question 4: final class -> không class nào kế thừa được PrimaryStudent
public final class PrimaryStudent extends Student {
	public PrimaryStudent(int id, String name) {
		super(id, name);
	}
}
