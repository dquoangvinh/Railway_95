package com.vti.entity;

import java.time.LocalDateTime;

// Group chứa object Account của người tạo (không chỉ chứa creatorId)
public class Group {
	private final int id;
	private final String name;
	private final Account creator;
	private final LocalDateTime createDate;

	public Group(int id, String name, Account creator, LocalDateTime createDate) {
		this.id = id;
		this.name = name;
		this.creator = creator;
		this.createDate = createDate;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Account getCreator() {
		return creator;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}
}
