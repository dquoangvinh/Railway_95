package com.vti.entity.exercise2;

// Exercise 2 - Question 2, 3
public class Student {
	private final int id; // Question 2: final -> khởi tạo xong thì không đổi được id
	private String name;

	public Student(int id, String name) {
		this.id = id;
		this.name = name;
	}

	// Question 3: final method -> class con không override được study()
	public final void study() {
		System.out.println("Đang học bài…");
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

	// Không có setId() vì id là final
}
