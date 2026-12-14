package com.vti.entity;

/** Employee có thêm kỹ năng chuyên môn (dev, test, java, sql, ...). */
public class Employee extends User {
	private final String proSkill;

	public Employee(int id, String fullName, String email, int projectId, String proSkill) {
		super(id, fullName, email, projectId);
		this.proSkill = proSkill;
	}

	public String getProSkill() {
		return proSkill;
	}

	@Override
	public Role getRole() {
		return Role.EMPLOYEE;
	}
}
