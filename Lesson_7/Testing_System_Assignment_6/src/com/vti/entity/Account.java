package com.vti.entity;

import com.vti.utils.ScannerUtils;

public final class Account {
	private int id;
	private String email;
	private String username;
	private String fullName;
	private int age;

	private final ScannerUtils scannerUtils = new ScannerUtils();

	// Question 10 + Question 12: nhập thông tin account ngay trong constructor, tuổi nhập bằng inputAccountAge()
	public Account() {
		System.out.print("Nhập id account: ");
		id = scannerUtils.inputInt("Id phải là số nguyên, mời nhập lại: ");
		System.out.print("Nhập email: ");
		email = scannerUtils.inputString();
		System.out.print("Nhập username: ");
		username = scannerUtils.inputString();
		System.out.print("Nhập full name: ");
		fullName = scannerUtils.inputString();
		age = inputAccountAge();
	}

	// Question 11: tuổi <= 0 thì throw InvalidAgeInputingException
	public int inputAge() throws InvalidAgeInputingException {
		System.out.print("Nhập tuổi: ");
		int inputAge = scannerUtils.inputInt("Wrong inputing! Please input an age as int, input again.");
		if (inputAge <= 0) {
			throw new InvalidAgeInputingException("The age must be greater than 0");
		}
		return inputAge;
	}

	// Question 12: gặp InvalidAgeInputingException thì in message, tuổi < 18 thì bắt nhập lại
	public int inputAccountAge() {
		while (true) {
			try {
				int inputAge = inputAge();
				if (inputAge < 18) {
					System.out.println("Your age must be greater than 18");
					continue;
				}
				return inputAge;
			} catch (InvalidAgeInputingException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	public int getId() {
		return id;
	}

	public int getAge() {
		return age;
	}

	@Override
	public String toString() {
		return "Account [id=" + id + ", email=" + email + ", username=" + username + ", fullName=" + fullName
				+ ", age=" + age + "]";
	}
}
