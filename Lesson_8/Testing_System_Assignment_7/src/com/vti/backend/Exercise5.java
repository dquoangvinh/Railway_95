package com.vti.backend;

import java.io.File;
import java.time.LocalDateTime;

import com.vti.entity.exercise5.MyException;
import com.vti.entity.exercise5.Student;
import com.vti.utils.FileManager;
import com.vti.utils.IOManager;
import com.vti.utils.LogUtils;
import com.vti.utils.ScannerUtils;

// Exercise 5: Demo File & IO Stream
public class Exercise5 {
	private static final String STUDENT_FILE = "data" + File.separator + "StudentInformation.txt";

	// Question 1
	public void question1() throws Exception {
		Student[] students = new Student[3];
		for (int i = 0; i < students.length; i++) {
			System.out.print("Nhập id student " + (i + 1) + ": ");
			int id = ScannerUtils.inputInt("Id phải là số nguyên, mời nhập lại: ");
			System.out.print("Nhập họ và tên student " + (i + 1) + ": ");
			String name = ScannerUtils.inputString();
			students[i] = new Student(id, name);
		}

		if (!FileManager.isFileExists(STUDENT_FILE)) {
			FileManager.createNewFile(STUDENT_FILE);
		}
		StringBuilder content = new StringBuilder();
		for (int i = 0; i < students.length; i++) {
			content.append("Student ").append(i + 1).append(':').append(System.lineSeparator());
			content.append("\tId: ").append(students[i].getId()).append(System.lineSeparator());
			content.append("\tHọ và tên: ").append(students[i].getName()).append(System.lineSeparator());
			content.append(System.lineSeparator());
		}
		IOManager.writeFile(STUDENT_FILE, false, content.toString());

		System.out.println("Nội dung file " + STUDENT_FILE + ":");
		System.out.print(IOManager.readFile(STUDENT_FILE));
	}

	// Question 2 - B3, B4, B5
	public void question2() throws Exception {
		try {
			int[] numbers = { 1, 2, 3 };
			System.out.println(numbers[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			LogUtils.writeLog(new MyException("Lấy phần tử ngoài mảng", e));
		}
		try {
			Integer.parseInt("abc");
		} catch (NumberFormatException e) {
			LogUtils.writeLog("Convert String sang int bị lỗi", e.toString(), e.getStackTrace(), LocalDateTime.now());
		}
		System.out.println("Các exception đã lưu trong file " + LogUtils.LOG_FOLDER + File.separator
				+ LogUtils.LOG_FILE_NAME + ":");
		for (MyException exception : LogUtils.readLogs()) {
			System.out.println(exception);
			System.out.println("------");
		}
	}
}
