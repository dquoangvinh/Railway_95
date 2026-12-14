package com.vti.entity;

import java.time.LocalDate;
import java.util.Arrays;

import com.vti.utils.ScannerUtils;

public class Group {
	private int id;
	private String name;
	private Account[] accounts;
	private LocalDate createDate;

	// Question 10: nhập thông tin group, hỏi người dùng có muốn thêm accounts không
	public Group() {
		ScannerUtils scannerUtils = new ScannerUtils();
		System.out.print("Nhập id group: ");
		id = scannerUtils.inputInt("Id phải là số nguyên, mời nhập lại: ");
		System.out.print("Nhập tên group: ");
		name = scannerUtils.inputString();
		createDate = LocalDate.now();

		System.out.print("Bạn có muốn thêm accounts vào group không? (Y/N): ");
		String answer = scannerUtils.inputString();
		if (answer.equalsIgnoreCase("Y")) {
			System.out.print("Bạn muốn thêm bao nhiêu account: ");
			int amount;
			while (true) {
				amount = scannerUtils.inputInt("Số lượng phải là số nguyên, mời nhập lại: ");
				if (amount > 0) {
					break;
				}
				System.out.print("Số lượng phải > 0, mời nhập lại: ");
			}
			accounts = new Account[amount];
			for (int i = 0; i < amount; i++) {
				System.out.println("--- Nhập account thứ " + (i + 1) + " ---");
				accounts[i] = new Account(); // mỗi account nhập vào là 1 object mới
			}
		} else {
			accounts = new Account[0];
		}
	}

	@Override
	public String toString() {
		return "Group [id=" + id + ", name=" + name + ", createDate=" + createDate + ", accounts="
				+ Arrays.toString(accounts) + "]";
	}
}
