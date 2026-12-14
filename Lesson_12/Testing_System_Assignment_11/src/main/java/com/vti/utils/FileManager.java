package com.vti.utils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

// Exercise 3: File
public class FileManager {
	public static final String FILE_EXISTS = "Error! File Exist.";
	public static final String FILE_NOT_EXISTS = "Error! File Not Exist.";
	public static final String PATH_IS_NOT_FOLDER = "Error! Path is not folder.";
	public static final String SOURCE_FILE_NOT_EXISTS = "Error! Source File Not Exist.";
	public static final String NEW_PATH_HAS_SAME_NAME = "Error! newPath has File same name.";
	public static final String NAME_EXISTS = "Error! Name is Exist.";
	public static final String FOLDER_EXISTS = "Error! Folder Exist.";

	private FileManager() {
	}

	// Question 1
	public static boolean isFileExists(String pathFile) {
		return new File(pathFile).exists();
	}

	// Question 2
	public static void createNewFile(String pathFile) throws Exception {
		if (isFileExists(pathFile)) {
			throw new Exception(FILE_EXISTS);
		}
		File file = new File(pathFile);
		File parent = file.getParentFile();
		if (parent != null && !parent.exists()) {
			parent.mkdirs();
		}
		file.createNewFile();
	}

	public static void createNewFile(String path, String fileName) throws Exception {
		createNewFile(path + File.separator + fileName);
	}

	// Question 4
	public static void deleteFile(String pathFile) throws Exception {
		if (!isFileExists(pathFile)) {
			throw new Exception(FILE_NOT_EXISTS);
		}
		new File(pathFile).delete();
	}

	// Question 5
	public static boolean isFolder(String path) {
		return new File(path).isDirectory();
	}

	// Question 6
	public static List<String> getAllFileName(String path) throws Exception {
		if (!isFolder(path)) {
			throw new Exception(PATH_IS_NOT_FOLDER);
		}
		List<String> fileNames = new ArrayList<>();
		File[] files = new File(path).listFiles();
		if (files != null) {
			for (File file : files) {
				fileNames.add(file.getName());
			}
		}
		return fileNames;
	}

	// Question 7
	public static void copyFile(String sourceFile, String destinationPath, String newName) throws Exception {
		if (!isFileExists(sourceFile)) {
			throw new Exception(SOURCE_FILE_NOT_EXISTS);
		}
		String newFile = destinationPath + File.separator + newName;
		if (isFileExists(newFile)) {
			throw new Exception(NEW_PATH_HAS_SAME_NAME);
		}
		Files.copy(Path.of(sourceFile), Path.of(newFile));
	}

	public static void copyFile(String sourceFile, String newPath) throws Exception {
		copyFile(sourceFile, newPath, new File(sourceFile).getName());
	}

	// Question 8
	public static void moveFile(String sourceFile, String destinationPath) throws Exception {
		if (!isFileExists(sourceFile)) {
			throw new Exception(FILE_NOT_EXISTS);
		}
		Path target = Path.of(destinationPath, new File(sourceFile).getName());
		if (isFileExists(target.toString())) {
			throw new Exception(NEW_PATH_HAS_SAME_NAME);
		}
		// Files.move: copy sang chỗ mới và xóa file cũ
		Files.move(Path.of(sourceFile), target);
	}

	// Question 9
	public static void renameFile(String pathFile, String newName) throws Exception {
		if (!isFileExists(pathFile)) {
			throw new Exception(FILE_NOT_EXISTS);
		}
		File oldFile = new File(pathFile);
		File newFile = new File(oldFile.getParentFile(), newName);
		if (newFile.exists()) {
			throw new Exception(NAME_EXISTS);
		}
		if (!oldFile.renameTo(newFile)) {
			throw new IOException("Cannot rename file " + pathFile);
		}
	}

	// Question 10
	public static void createNewFolder(String newPathFolder) throws Exception {
		if (isFileExists(newPathFolder)) {
			throw new Exception(FOLDER_EXISTS);
		}
		new File(newPathFolder).mkdirs();
	}

	// Question 11: trùng tên thì thêm (1), (2)... vào sau tên file như Windows
	public static String downloadFile(String fileLink, String folder) throws Exception {
		File folderFile = new File(folder);
		if (!folderFile.exists()) {
			folderFile.mkdirs();
		}
		String fileName = fileLink.substring(fileLink.lastIndexOf('/') + 1);
		if (fileName.contains("?")) {
			fileName = fileName.substring(0, fileName.indexOf('?'));
		}
		File target = new File(folderFile, fileName);
		int dotIndex = fileName.lastIndexOf('.');
		String baseName = dotIndex > 0 ? fileName.substring(0, dotIndex) : fileName;
		String extension = dotIndex > 0 ? fileName.substring(dotIndex) : "";
		int counter = 1;
		while (target.exists()) {
			target = new File(folderFile, baseName + " (" + counter + ")" + extension);
			counter++;
		}
		try (InputStream in = URI.create(fileLink).toURL().openStream()) {
			Files.copy(in, target.toPath(), StandardCopyOption.REPLACE_EXISTING);
		}
		return target.getPath();
	}
}
