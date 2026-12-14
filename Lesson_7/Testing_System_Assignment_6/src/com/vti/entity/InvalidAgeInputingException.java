package com.vti.entity;

// Question 11: custom exception
public class InvalidAgeInputingException extends Exception {
	private static final long serialVersionUID = 1L;

	public InvalidAgeInputingException(String message) {
		super(message);
	}
}
