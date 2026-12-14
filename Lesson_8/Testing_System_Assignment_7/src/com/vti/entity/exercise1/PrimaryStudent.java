package com.vti.entity.exercise1;

// Question 6
public class PrimaryStudent extends Student {
	private static int primaryCount;

	public PrimaryStudent(int id, String name) {
		super(id, name);
		primaryCount++;
	}

	public static int getPrimaryCount() {
		return primaryCount;
	}
}
