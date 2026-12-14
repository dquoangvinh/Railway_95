package com.vti.entity.exercise1;

// Exercise 1: Static (Question 1, 2, 4, 5, 7)
public class Student {
	// Question 7: chỉ cho phép tạo tối đa 7 học sinh
	public static final int MAX_STUDENT = 7;

	private static String college; // Question 1: dùng chung cho mọi student
	private static int moneyGroup; // Question 2: quỹ lớp dùng chung
	private static int count; // Question 5: đếm số Student được sinh ra

	private int id;
	private String name;

	public Student(int id, String name) {
		if (count >= MAX_STUDENT) {
			throw new IllegalStateException("Chỉ được tạo tối đa " + MAX_STUDENT + " học sinh!");
		}
		this.id = id;
		this.name = name;
		count++;
	}

	// Question 4a
	public static void setCollege(String newCollege) {
		college = newCollege;
	}

	// Question 4b
	public static String getCollege() {
		return college;
	}

	// Question 2: nộp quỹ
	public void payMoneyGroup(int money) {
		moneyGroup += money;
	}

	// Question 2: lấy tiền quỹ
	public void takeMoneyGroup(int money) {
		moneyGroup -= money;
	}

	public static int getMoneyGroup() {
		return moneyGroup;
	}

	public static int getCount() {
		return count;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", college=" + college + "]";
	}
}
