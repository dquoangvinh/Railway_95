package com.vti.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;

// Exercise 4: IO Stream
public class IOManager {
	public static final String FILE_NOT_EXISTS = "Error! File Not Exist.";
	public static final String OBJECT_IS_NULL = "Error! Object is Null.";

	private IOManager() {
	}

	// Question 1
	public static String readFile(String pathFile) throws Exception {
		if (!FileManager.isFileExists(pathFile)) {
			throw new Exception(FILE_NOT_EXISTS);
		}
		StringBuilder content = new StringBuilder();
		try (BufferedReader reader = new BufferedReader(new FileReader(pathFile, StandardCharsets.UTF_8))) {
			String line;
			while ((line = reader.readLine()) != null) {
				content.append(line).append(System.lineSeparator());
			}
		}
		return content.toString();
	}

	// Question 2: isContinuing = false -> ghi đè, true -> ghi tiếp vào cuối file
	public static void writeFile(String pathFile, boolean isContinuing, String content) throws Exception {
		if (!FileManager.isFileExists(pathFile)) {
			throw new Exception(FILE_NOT_EXISTS);
		}
		try (FileWriter writer = new FileWriter(pathFile, StandardCharsets.UTF_8, isContinuing)) {
			writer.write(content);
		}
	}

	// Question 3
	public static void writeObject(Object object, String path, String fileName) throws Exception {
		if (object == null) {
			throw new Exception(OBJECT_IS_NULL);
		}
		File folder = new File(path);
		if (!folder.exists()) {
			folder.mkdirs();
		}
		// FileOutputStream mặc định ghi đè file cũ nếu đã tồn tại
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(new File(folder, fileName)))) {
			out.writeObject(object);
		}
	}

	// Question 4
	public static Object readObject(String filePath) throws Exception {
		if (!FileManager.isFileExists(filePath)) {
			throw new Exception(FILE_NOT_EXISTS);
		}
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
			return in.readObject();
		} catch (IOException | ClassNotFoundException e) {
			throw new Exception("Error! Cannot read object from file: " + filePath, e);
		}
	}
}
