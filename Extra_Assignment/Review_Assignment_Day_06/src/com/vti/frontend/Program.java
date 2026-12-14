package com.vti.frontend;

import java.util.List;
import java.util.Random;

import com.vti.backend.Exercise1;
import com.vti.backend.Exercise2;
import com.vti.entity.exercise2.StudentRecord;

public class Program {
	public static void main(String[] args) {
		System.out.println("===== EXERCISE 1 =====");
		new Exercise1().demo();

		System.out.println("\n===== EXERCISE 2 =====");
		Exercise2 exercise2 = new Exercise2(new Random());
		List<StudentRecord> students = exercise2.createStudents();
		exercise2.printInfo(students);
		System.out.println();
		exercise2.createScores(students);
		exercise2.printScores(exercise2.rank(students));
	}
}
