package com.vti.entity.exercise1;

// Question 6
public class SecondaryStudent extends Student {
	private static int secondaryCount;

	public SecondaryStudent(int id, String name) {
		super(id, name);
		secondaryCount++;
	}

	public static int getSecondaryCount() {
		return secondaryCount;
	}
}
