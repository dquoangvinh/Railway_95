package com.vti.backend;

import java.util.Date;

import com.vti.entity.Student;

// Exercise 2: Annotations
public class Exercise2 {

	// Question 1: constructor Date(int, int, int) đã bị @Deprecated nên java cảnh báo
	// -> dùng @SuppressWarnings("deprecation") để tắt cảnh báo
	@SuppressWarnings("deprecation")
	public void question1() {
		Date date = new Date(2020 - 1900, 5 - 1, 18); // năm tính từ 1900, tháng tính từ 0
		System.out.println("Date: " + date);
	}

	// Question 2
	@SuppressWarnings("deprecation")
	public void question2() {
		// B2
		Student student = new Student("Nguyễn Văn A");
		System.out.println("Tên student: " + student.getName());
		// Code cũ vẫn giữ nguyên, getId() đã bị đánh dấu @Deprecated
		System.out.println("Id (getter cũ): " + student.getId());
		// B5: dùng getter mới
		System.out.println("Id (getter mới): " + student.getMSV());
	}
}
