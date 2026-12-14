package com.vti.entity;

/** Manager có thêm số năm đã quản lý. */
public class Manager extends User {
	private final int expInYear;

	public Manager(int id, String fullName, String email, int projectId, int expInYear) {
		super(id, fullName, email, projectId);
		this.expInYear = expInYear;
	}

	public int getExpInYear() {
		return expInYear;
	}

	@Override
	public Role getRole() {
		return Role.MANAGER;
	}
}
