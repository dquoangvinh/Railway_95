package com.vti.backend;

import java.io.File;

import com.vti.utils.FileManager;

// Exercise 3: File - demo các method của FileManager trong folder data/exercise3
public class Exercise3 {
	private static final String FOLDER = "data" + File.separator + "exercise3";

	public void demo(String downloadLink) {
		String file = FOLDER + File.separator + "Test.txt";
		run("Q10 createNewFolder", () -> FileManager.createNewFolder(FOLDER));
		run("Q10 createNewFolder lần 2", () -> FileManager.createNewFolder(FOLDER));
		System.out.println("Q1 isFileExists(" + file + ") = " + FileManager.isFileExists(file));
		run("Q2 createNewFile", () -> FileManager.createNewFile(FOLDER, "Test.txt"));
		run("Q2 createNewFile lần 2", () -> FileManager.createNewFile(file));
		System.out.println("Q1 isFileExists(" + file + ") = " + FileManager.isFileExists(file));
		System.out.println("Q5 isFolder(" + FOLDER + ") = " + FileManager.isFolder(FOLDER));
		System.out.println("Q5 isFolder(" + file + ") = " + FileManager.isFolder(file));
		run("Q6 getAllFileName", () -> System.out.println("    " + FileManager.getAllFileName(FOLDER)));
		run("Q6 getAllFileName của 1 file", () -> FileManager.getAllFileName(file));
		String backupFolder = FOLDER + File.separator + "backup";
		run("Q10 createNewFolder backup", () -> FileManager.createNewFolder(backupFolder));
		run("Q7 copyFile (đổi tên)", () -> FileManager.copyFile(file, backupFolder, "Test_copy.txt"));
		run("Q7 copyFile (giữ tên)", () -> FileManager.copyFile(file, backupFolder));
		run("Q7 copyFile trùng tên", () -> FileManager.copyFile(file, backupFolder));
		run("Q7 copyFile file nguồn không tồn tại", () -> FileManager.copyFile("abc.txt", backupFolder));
		run("Q9 renameFile", () -> FileManager.renameFile(backupFolder + File.separator + "Test.txt", "Renamed.txt"));
		run("Q9 renameFile trùng tên",
				() -> FileManager.renameFile(backupFolder + File.separator + "Renamed.txt", "Test_copy.txt"));
		run("Q8 moveFile", () -> FileManager.moveFile(backupFolder + File.separator + "Renamed.txt", FOLDER));
		run("Q6 getAllFileName", () -> System.out.println("    " + FileManager.getAllFileName(FOLDER)));
		run("Q4 deleteFile", () -> FileManager.deleteFile(FOLDER + File.separator + "Renamed.txt"));
		run("Q4 deleteFile không tồn tại", () -> FileManager.deleteFile(FOLDER + File.separator + "Renamed.txt"));
		if (downloadLink != null && !downloadLink.isBlank()) {
			String downloadFolder = FOLDER + File.separator + "download";
			run("Q11 downloadFile lần 1",
					() -> System.out.println("    -> " + FileManager.downloadFile(downloadLink, downloadFolder)));
			run("Q11 downloadFile lần 2",
					() -> System.out.println("    -> " + FileManager.downloadFile(downloadLink, downloadFolder)));
		}
	}

	@FunctionalInterface
	private interface Action {
		void run() throws Exception;
	}

	private static void run(String title, Action action) {
		try {
			action.run();
			System.out.println(title + ": OK");
		} catch (Exception e) {
			System.out.println(title + ": " + e.getMessage());
		}
	}
}
