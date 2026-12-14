package com.vti.entity.exercise1;

import java.util.ArrayList;
import java.util.List;

// Lớp tín chỉ: tên lớp, môn học, thời gian học, phòng, số lượng sinh viên đăng ký, giáo viên dạy
public class CreditClass {
	private final String name;
	private final Subject subject;
	private final String schedule;
	private final Classroom classroom;
	private final int maxStudents;
	private final Teacher teacher;
	private final List<Student> students = new ArrayList<>();

	public CreditClass(String name, Subject subject, String schedule, Classroom classroom, int maxStudents,
			Teacher teacher) {
		this.name = name;
		this.subject = subject;
		this.schedule = schedule;
		this.classroom = classroom;
		this.maxStudents = Math.min(maxStudents, classroom.getSeats());
		this.teacher = teacher;
	}

	boolean addStudent(Student student) {
		if (students.size() >= maxStudents) {
			System.out.println("Lớp " + name + " đã đủ " + maxStudents + " sinh viên!");
			return false;
		}
		students.add(student);
		return true;
	}

	public int getRegisteredCount() {
		return students.size();
	}

	public String getName() {
		return name;
	}

	public Subject getSubject() {
		return subject;
	}

	public String getSchedule() {
		return schedule;
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public Classroom getClassroom() {
		return classroom;
	}

	@Override
	public String toString() {
		return name + " - " + subject.getName() + " - " + schedule + " - phòng " + classroom.getName() + " - "
				+ students.size() + "/" + maxStudents + " SV - GV " + teacher.getName();
	}
}
