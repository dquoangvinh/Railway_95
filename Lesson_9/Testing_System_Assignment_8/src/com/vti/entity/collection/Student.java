package com.vti.entity.collection;

import java.util.Objects;

// Exercise 1: Student có id tự tăng
public class Student {
	private static int counter;

	private final int id;
	private String name;

	public Student(String name) {
		this.id = ++counter;
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	// 2 student là 1 nếu cùng id (dùng cho Set ở Question 3)
	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Student)) {
			return false;
		}
		return id == ((Student) o).id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
}
