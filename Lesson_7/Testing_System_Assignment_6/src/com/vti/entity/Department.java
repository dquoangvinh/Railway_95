package com.vti.entity;

import com.vti.utils.ScannerUtils;

public class Department {
	private int id;
	private String name;

	// Question 9: nhập thông tin ngay trong constructor
	public Department() {
		ScannerUtils scannerUtils = new ScannerUtils();
		System.out.print("Nhập id phòng ban: ");
		id = scannerUtils.inputInt("Id phải là số nguyên, mời nhập lại: ");
		System.out.print("Nhập tên phòng ban: ");
		name = scannerUtils.inputString();
	}

	public Department(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "Department [id=" + id + ", name=" + name + "]";
	}
}
