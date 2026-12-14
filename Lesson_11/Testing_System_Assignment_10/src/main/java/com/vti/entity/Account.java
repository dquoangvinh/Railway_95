package com.vti.entity;

import java.time.LocalDateTime;

public class Account {
	private int id;
	private String email;
	private String username;
	private String fullName;
	private Department department;
	private int positionId;
	private LocalDateTime createDate;

	public Account() {
	}

	public Account(int id, String email, String username, String fullName, Department department, int positionId,
			LocalDateTime createDate) {
		this.id = id;
		this.email = email;
		this.username = username;
		this.fullName = fullName;
		this.department = department;
		this.positionId = positionId;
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

	public int getPositionId() {
		return positionId;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}

	@Override
	public String toString() {
		return "Account [id=" + id + ", email=" + email + ", username=" + username + ", fullName=" + fullName
				+ ", department=" + (department == null ? null : department.getName()) + ", positionId=" + positionId
				+ ", createDate=" + createDate + "]";
	}
}
