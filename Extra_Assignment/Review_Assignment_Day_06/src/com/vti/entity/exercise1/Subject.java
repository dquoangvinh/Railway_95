package com.vti.entity.exercise1;

public class Subject {
	private final String code;
	private final String name;
	private final int credits;

	public Subject(String code, String name, int credits) {
		this.code = code;
		this.name = name;
		this.credits = credits;
	}

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}

	public int getCredits() {
		return credits;
	}
}
