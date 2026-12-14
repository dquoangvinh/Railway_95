package com.vti.entity.generic;

// Exercise 3 - Question 1: id có thể là int, long, float, double...
public class Student<T> {
	private final T id;
	private final String name;

	public Student(T id, String name) {
		this.id = id;
		this.name = name;
	}

	public T getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + " (" + id.getClass().getSimpleName() + "), name=" + name + "]";
	}
}
