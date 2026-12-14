package com.vti.backend;

import com.vti.entity.exercise2.MyMath;
import com.vti.entity.exercise2.PrimaryStudent;
import com.vti.entity.exercise2.SecondaryStudent;
import com.vti.entity.exercise2.Student;

// Exercise 2: Final
public class Exercise2 {

	// Question 1
	public void question1() {
		System.out.println("MyMath.sum(5) = 5 + PI = " + MyMath.sum(5));
		System.out.println("Không thể gán PI = 3.15 vì PI là final (xem comment trong MyMath.sum)");
	}

	// Question 2, 3, 4
	public void question2To4() {
		Student student = new Student(1, "Nguyễn Văn A");
		// student.setId(2); -> không có setter, và id là final nên không gán lại được
		System.out.println("Student id = " + student.getId() + ", name = " + student.getName());

		Student[] students = { new PrimaryStudent(2, "Primary"), new SecondaryStudent(3, "Secondary") };
		for (Student s : students) {
			System.out.print(s.getName() + ": ");
			s.study(); // study() là final -> mọi loại student học bài giống nhau
		}
		// class X extends PrimaryStudent {} -> lỗi compile vì PrimaryStudent là final class
	}
}
