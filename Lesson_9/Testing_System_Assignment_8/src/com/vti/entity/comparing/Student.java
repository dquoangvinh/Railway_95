package com.vti.entity.comparing;

import java.time.LocalDate;

// Exercise 2 - Question 1: Comparable sắp xếp theo name
public class Student implements Comparable<Student> {
	private final int id;
	private final String name;
	private final LocalDate birthDate;
	private final float score;

	public Student(int id, String name, LocalDate birthDate, float score) {
		this.id = id;
		this.name = name;
		this.birthDate = birthDate;
		this.score = score;
	}

	@Override
	public int compareTo(Student other) {
		return name.compareTo(other.name);
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public float getScore() {
		return score;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", birthDate=" + birthDate + ", score=" + score + "]";
	}
}
