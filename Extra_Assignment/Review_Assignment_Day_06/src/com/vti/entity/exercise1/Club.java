package com.vti.entity.exercise1;

import java.util.ArrayList;
import java.util.List;

public class Club {
	private final String name;
	private final Teacher advisor;
	private final List<Student> members = new ArrayList<>();

	public Club(String name, Teacher advisor) {
		this.name = name;
		this.advisor = advisor;
	}

	public void join(Student student) {
		if (!members.contains(student)) {
			members.add(student);
			System.out.println(student.getName() + " tham gia câu lạc bộ " + name);
		}
	}

	public int getMemberCount() {
		return members.size();
	}

	@Override
	public String toString() {
		return "CLB " + name + " (cố vấn: " + advisor.getName() + ", " + members.size() + " thành viên)";
	}
}
