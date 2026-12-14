package com.vti.entity;

/** Thuộc tính chung của mọi user. Password không giữ trong object, chỉ dùng lúc login. */
public abstract class User {
	private final int id;
	private final String fullName;
	private final String email;
	private final int projectId;

	protected User(int id, String fullName, String email, int projectId) {
		this.id = id;
		this.fullName = fullName;
		this.email = email;
		this.projectId = projectId;
	}

	public int getId() {
		return id;
	}

	public String getFullName() {
		return fullName;
	}

	public String getEmail() {
		return email;
	}

	public int getProjectId() {
		return projectId;
	}

	public abstract Role getRole();
}
