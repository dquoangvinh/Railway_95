package com.vti.entity;

import java.time.LocalDateTime;

// Question 2: config theo hướng đối tượng, Account chứa object Department và Position (không chỉ chứa id)
public class Account {
	private final int id;
	private final String email;
	private final String username;
	private final String fullName;
	private final Department department;
	private final Position position;
	private final LocalDateTime createDate;

	public Account(int id, String email, String username, String fullName, Department department, Position position,
			LocalDateTime createDate) {
		this.id = id;
		this.email = email;
		this.username = username;
		this.fullName = fullName;
		this.department = department;
		this.position = position;
		this.createDate = createDate;
	}

	public int getId() {
		return id;
	}

	public String getEmail() {
		return email;
	}

	public String getUsername() {
		return username;
	}

	public String getFullName() {
		return fullName;
	}

	public Department getDepartment() {
		return department;
	}

	public Position getPosition() {
		return position;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}
}
