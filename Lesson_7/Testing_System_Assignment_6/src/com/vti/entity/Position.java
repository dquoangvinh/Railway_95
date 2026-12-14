package com.vti.entity;

import com.vti.utils.ScannerUtils;

public class Position {
	private int id;
	private PositionName name;

	// Question 9: nhập thông tin ngay trong constructor
	public Position() {
		ScannerUtils scannerUtils = new ScannerUtils();
		System.out.print("Nhập id position: ");
		id = scannerUtils.inputInt("Id phải là số nguyên, mời nhập lại: ");
		while (true) {
			System.out.print("Chọn position (1: DEV, 2: TEST, 3: SCRUM_MASTER, 4: PM): ");
			int choose = scannerUtils.inputInt("Phải nhập số từ 1 tới 4, mời nhập lại: ");
			if (choose >= 1 && choose <= PositionName.values().length) {
				name = PositionName.values()[choose - 1];
				return;
			}
			System.out.println("Phải nhập số từ 1 tới 4.");
		}
	}

	public int getId() {
		return id;
	}

	public PositionName getName() {
		return name;
	}

	@Override
	public String toString() {
		return "Position [id=" + id + ", name=" + name + "]";
	}
}
