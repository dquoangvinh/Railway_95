package com.vti.utils;

import java.io.File;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.exercise5.MyException;

// Exercise 5 - Question 2 - B2: lưu các exception vào file Exception.ser
public class LogUtils {
	public static final String LOG_FOLDER = "data";
	public static final String LOG_FILE_NAME = "Exception.ser";

	private LogUtils() {
	}

	public static void writeLog(String message, String reason, StackTraceElement[] stackTrace, LocalDateTime time)
			throws Exception {
		writeLog(new MyException(message, reason, stackTrace, time));
	}

	// Đọc danh sách log cũ, thêm exception mới vào rồi ghi lại để không mất log cũ
	public static void writeLog(MyException exception) throws Exception {
		List<MyException> logs = readLogs();
		logs.add(exception);
		IOManager.writeObject(new ArrayList<>(logs), LOG_FOLDER, LOG_FILE_NAME);
	}

	// B4: đọc thông tin trong file Exception
	@SuppressWarnings("unchecked")
	public static List<MyException> readLogs() throws Exception {
		String path = LOG_FOLDER + File.separator + LOG_FILE_NAME;
		if (!FileManager.isFileExists(path)) {
			return new ArrayList<>();
		}
		return (List<MyException>) IOManager.readObject(path);
	}
}
