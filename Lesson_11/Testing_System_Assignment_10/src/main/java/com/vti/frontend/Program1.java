package com.vti.frontend;

import com.vti.backend.Exercise1;
import com.vti.entity.Position;
import com.vti.utils.JdbcUtils;
import com.vti.utils.ScannerUtils;

// Exercise 1: Basic
public class Program1 {
	public static void main(String[] args) throws Exception {
		JdbcUtils jdbcUtils = new JdbcUtils();
		Exercise1 exercise1 = new Exercise1(jdbcUtils);
		try {
			exercise1.question1();
			printPositions(exercise1);
			exercise1.createPosition(ScannerUtils.inputString("Q3 - Nhập tên position muốn tạo: "));
			printPositions(exercise1);
			run("Q4 - Update position id = 5 thành Dev", () -> exercise1.updatePositionName(5, "Dev"));
			int id = ScannerUtils.inputInt("Q5 - Nhập id position muốn xóa: ");
			run("Q5 - Delete position id = " + id, () -> exercise1.deletePosition(id));
			printPositions(exercise1);
		} finally {
			jdbcUtils.disconnect();
		}
	}

	private static void printPositions(Exercise1 exercise1) throws Exception {
		System.out.println("Q2 - Danh sách position:");
		for (Position position : exercise1.getPositions()) {
			System.out.println("  " + position);
		}
	}

	interface Action {
		void run() throws Exception;
	}

	static void run(String title, Action action) {
		try {
			action.run();
			System.out.println(title + ": thành công");
		} catch (Exception e) {
			System.out.println(title + ": " + e.getMessage());
		}
	}
}
