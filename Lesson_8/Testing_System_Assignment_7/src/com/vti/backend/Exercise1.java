package com.vti.backend;

import com.vti.entity.exercise1.HinhChuNhat;
import com.vti.entity.exercise1.HinhHoc;
import com.vti.entity.exercise1.HinhHocException;
import com.vti.entity.exercise1.HinhTron;
import com.vti.entity.exercise1.MyMath;
import com.vti.entity.exercise1.PrimaryStudent;
import com.vti.entity.exercise1.SecondaryStudent;
import com.vti.entity.exercise1.Student;
import com.vti.utils.ScannerUtils;

// Exercise 1: Static
public class Exercise1 {

	// Question 1 + Question 4
	public void question1() {
		Student[] students = { new Student(1, "Nguyễn Văn A"), new Student(2, "Nguyễn Văn B"),
				new Student(3, "Nguyễn Văn C") };
		Student.setCollege("Đại học bách khoa");
		for (Student student : students) {
			System.out.println(student);
		}
		Student.setCollege("Đại học công nghệ");
		System.out.println("Sau khi chuyển trường, college = " + Student.getCollege());
		for (Student student : students) {
			System.out.println(student);
		}

		// Question 2: quỹ lớp dùng chung
		for (Student student : students) {
			student.payMoneyGroup(100_000);
		}
		System.out.println("B1 - Mỗi student nộp 100k, quỹ còn: " + Student.getMoneyGroup());
		students[0].takeMoneyGroup(50_000);
		System.out.println("B2 - Student 1 lấy 50k mua bim bim, kẹo, quỹ còn: " + Student.getMoneyGroup());
		students[1].takeMoneyGroup(20_000);
		System.out.println("B3 - Student 2 lấy 20k mua bánh mì, quỹ còn: " + Student.getMoneyGroup());
		students[2].takeMoneyGroup(150_000);
		System.out.println("B4 - Student 3 lấy 150k mua đồ dùng học tập, quỹ còn: " + Student.getMoneyGroup());
		for (Student student : students) {
			student.payMoneyGroup(50_000);
		}
		System.out.println("B5 - Mỗi student đóng thêm 50k, quỹ còn: " + Student.getMoneyGroup());
	}

	// Question 3
	public void question3() {
		System.out.println("MyMath.max(5, 7) = " + MyMath.max(5, 7));
		System.out.println("MyMath.min(5, 7) = " + MyMath.min(5, 7));
		System.out.println("MyMath.sum(5, 7) = " + MyMath.sum(5, 7));
	}

	// Question 5, 6, 7
	public void question5To7() {
		new PrimaryStudent(11, "Primary 1");
		new PrimaryStudent(12, "Primary 2");
		new SecondaryStudent(21, "Secondary 1");
		new SecondaryStudent(22, "Secondary 2");
		new SecondaryStudent(23, "Secondary 3");
		new SecondaryStudent(24, "Secondary 4");
		System.out.println("Số Student đã sinh ra: " + Student.getCount());
		System.out.println("Số PrimaryStudent: " + PrimaryStudent.getPrimaryCount());
		System.out.println("Số SecondaryStudent: " + SecondaryStudent.getSecondaryCount());
		try {
			// Question 7: đã có 6 student, tạo thêm tới khi vượt quá 7 để thấy bị chặn
			while (true) {
				new Student(100 + Student.getCount(), "Student mới");
				System.out.println("Tạo thêm 1 student, tổng: " + Student.getCount());
			}
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	// Question 8
	public void question8() {
		try {
			for (int i = 1; i <= 6; i++) {
				HinhHoc hinh = (i % 2 == 0) ? new HinhChuNhat(i, i + 1) : new HinhTron(i);
				System.out.printf("Hình %d (%s): chu vi = %.2f, diện tích = %.2f%n", i,
						hinh.getClass().getSimpleName(), hinh.tinhChuVi(), hinh.tinhDienTich());
			}
		} catch (HinhHocException e) {
			System.out.println(e.getMessage());
		}
	}

	// Question 9
	public void question9() {
		System.out.print("Nhập 1 số int (ScannerUtils static): ");
		int number = ScannerUtils.inputInt("Phải nhập số int, mời nhập lại: ");
		System.out.println("Bạn đã nhập: " + number);
	}
}
