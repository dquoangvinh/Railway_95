package com.vti.entity.exercise2;

import java.time.LocalDate;

public class StudentRecord {
	public static final String[] SUBJECTS = { "Phân tích yêu cầu", "Thiết kế phần mềm", "Lập trình Java",
			"Code và Unit Test", "Management Tool" };

	private final String id;
	private final String fullName;
	private final LocalDate birthDate;
	private final int[] scores = new int[SUBJECTS.length];
	private int rank;

	public StudentRecord(String id, String fullName, LocalDate birthDate) {
		this.id = id;
		this.fullName = fullName;
		this.birthDate = birthDate;
	}

	public void setScore(int subjectIndex, int score) {
		scores[subjectIndex] = score;
	}

	public int getScore(int subjectIndex) {
		return scores[subjectIndex];
	}

	public double getAverage() {
		int total = 0;
		for (int score : scores) {
			total += score;
		}
		return (double) total / scores.length;
	}

	public String getId() {
		return id;
	}

	public String getFullName() {
		return fullName;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}
}
