package com.vti.entity.exercise1;

public abstract class Person {
	private final String id;
	private final String name;
	private final int age;
	private final String hometown;
	private final String phone;

	protected Person(String id, String name, int age, String hometown, String phone) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.hometown = hometown;
		this.phone = phone;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getHometown() {
		return hometown;
	}

	public String getPhone() {
		return phone;
	}

	public abstract void introduce();
}
