package com.vti.backend;

import java.io.File;
import java.time.LocalDate;

import com.vti.utils.FileManager;
import com.vti.utils.IOManager;

// Exercise 4: IO Stream - demo IOManager
public class Exercise4 {
	private static final String FOLDER = "data" + File.separator + "exercise4";

	public void demo() {
		String file = FOLDER + File.separator + "content.txt";
		try {
			if (!FileManager.isFileExists(file)) {
				FileManager.createNewFile(file);
			}
			IOManager.writeFile(file, false, "Dòng 1" + System.lineSeparator());
			IOManager.writeFile(file, true, "Dòng 2 (ghi tiếp)" + System.lineSeparator());
			System.out.println("Q1, Q2 readFile:");
			System.out.print(IOManager.readFile(file));
			IOManager.writeFile(file, false, "Ghi đè toàn bộ" + System.lineSeparator());
			System.out.print("Sau khi ghi đè: " + IOManager.readFile(file));

			IOManager.writeObject(LocalDate.of(2020, 5, 18), FOLDER + File.separator + "objects", "date.ser");
			System.out.println("Q3, Q4 readObject: " + IOManager.readObject(FOLDER + File.separator + "objects"
					+ File.separator + "date.ser"));
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		try {
			IOManager.readFile(FOLDER + File.separator + "not_exist.txt");
		} catch (Exception e) {
			System.out.println("Q1 readFile file không tồn tại: " + e.getMessage());
		}
		try {
			IOManager.writeObject(null, FOLDER, "null.ser");
		} catch (Exception e) {
			System.out.println("Q3 writeObject null: " + e.getMessage());
		}
	}
}
