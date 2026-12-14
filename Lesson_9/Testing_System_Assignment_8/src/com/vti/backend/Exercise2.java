package com.vti.backend;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.vti.entity.comparing.Student;

// Exercise 2: Comparing
public class Exercise2 {
	private final List<Student> students = new ArrayList<>();

	public Exercise2() {
		students.add(new Student(1, "Nguyễn Văn Nam", LocalDate.of(2000, 5, 12), 8.5f));
		students.add(new Student(2, "Lê Văn An", LocalDate.of(2001, 1, 20), 7.0f));
		students.add(new Student(3, "Nguyễn Văn Nam", LocalDate.of(1999, 3, 3), 9.0f));
		students.add(new Student(4, "Lê Văn An", LocalDate.of(2001, 1, 20), 6.5f));
		students.add(new Student(5, "Trần Thị Bình", LocalDate.of(2000, 8, 8), 8.0f));
	}

	// Question 1: Comparable
	public void question1() {
		List<Student> sorted = new ArrayList<>(students);
		Collections.sort(sorted);
		System.out.println("Question 1 - Sắp xếp theo name (Comparable):");
		sorted.forEach(System.out::println);
	}

	// Question 2: Comparator name -> ngày sinh -> điểm
	public void question2() {
		List<Student> sorted = new ArrayList<>(students);
		sorted.sort(Comparator.comparing(Student::getName).thenComparing(Student::getBirthDate)
				.thenComparing(Student::getScore));
		System.out.println("Question 2 - Sắp xếp theo name, ngày sinh, điểm (Comparator):");
		sorted.forEach(System.out::println);
	}
}
