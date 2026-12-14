package com.vti.entity.exercise5;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

// Exercise 5 - Question 2 - B1: Exception là Serializable nên ghi được ra file bằng ObjectOutputStream
public final class MyException extends Exception {
	private static final long serialVersionUID = 1L;
	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

	private final String reason;
	private final LocalDateTime time;

	public MyException(String message, String reason, StackTraceElement[] stackTrace, LocalDateTime time) {
		super(message);
		this.reason = reason;
		this.time = time;
		setStackTrace(stackTrace);
	}

	public MyException(String message, Throwable cause) {
		this(message, cause.toString(), cause.getStackTrace(), LocalDateTime.now());
	}

	public String getReason() {
		return reason;
	}

	public LocalDateTime getTime() {
		return time;
	}

	@Override
	public String toString() {
		return "Time: " + time.format(FORMATTER) + System.lineSeparator() + "Message: " + getMessage()
				+ System.lineSeparator() + "Reason: " + reason + System.lineSeparator() + "StackTrace: "
				+ Arrays.toString(getStackTrace());
	}
}
