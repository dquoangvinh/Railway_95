package com.vti.entity;

// Exercise 2 - Question 2
public class Student {
	private static int counter;

	private final int id;
	private final String name;

	public Student(String name) {
		this.id = ++counter; // id tự động tăng
		this.name = name;
	}

	/**
	 * B1: getter mặc định của id.
	 *
	 * @deprecated B4: method cũ, không dùng nữa. Hãy dùng {@link #getMSV()} để lấy id dạng "MSV: " + id.
	 */
	@Deprecated
	public int getId() {
		return id;
	}

	// B3: getter mới của id
	public String getMSV() {
		return "MSV: " + id;
	}

	public String getName() {
		return name;
	}
}
