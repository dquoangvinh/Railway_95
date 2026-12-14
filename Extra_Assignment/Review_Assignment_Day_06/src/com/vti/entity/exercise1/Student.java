package com.vti.entity.exercise1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student extends Person {
	private final StudentLevel level;
	private final int enrollmentYear;
	private final List<CreditClass> registeredClasses = new ArrayList<>();
	private final Map<Subject, Double> scores = new HashMap<>();
	private long paidTuition;

	public Student(String id, String name, int age, String hometown, String phone, StudentLevel level,
			int enrollmentYear) {
		super(id, name, age, hometown, phone);
		this.level = level;
		this.enrollmentYear = enrollmentYear;
	}

	// Sinh viên đăng ký lớp tín chỉ
	public boolean registerClass(CreditClass creditClass) {
		if (registeredClasses.contains(creditClass)) {
			System.out.println(getName() + " đã đăng ký lớp " + creditClass.getName() + " rồi!");
			return false;
		}
		if (!creditClass.addStudent(this)) {
			return false;
		}
		registeredClasses.add(creditClass);
		return true;
	}

	public void study() {
		System.out.println(getName() + " đang học bài.");
	}

	public void doHomework(Subject subject) {
		System.out.println(getName() + " đang làm bài tập môn " + subject.getName() + ".");
	}

	public void receiveScore(Subject subject, double score) {
		scores.put(subject, score);
	}

	// Tín chỉ tích lũy = tổng tín chỉ các môn đã qua (>= 4 điểm)
	public int getAccumulatedCredits() {
		int credits = 0;
		for (Map.Entry<Subject, Double> entry : scores.entrySet()) {
			if (entry.getValue() >= 4) {
				credits += entry.getKey().getCredits();
			}
		}
		return credits;
	}

	public boolean canGraduate() {
		return getAccumulatedCredits() >= level.getRequiredCredits();
	}

	public int getRegisteredCredits() {
		int credits = 0;
		for (CreditClass creditClass : registeredClasses) {
			credits += creditClass.getSubject().getCredits();
		}
		return credits;
	}

	public void payTuition(long amount) {
		paidTuition += amount;
	}

	public long getPaidTuition() {
		return paidTuition;
	}

	public StudentLevel getLevel() {
		return level;
	}

	public int getExpectedGraduationYear() {
		return enrollmentYear + level.getTrainingYears();
	}

	public List<CreditClass> getRegisteredClasses() {
		return new ArrayList<>(registeredClasses);
	}

	@Override
	public void introduce() {
		System.out.println("Sinh viên " + getName() + " (" + getId() + "), hệ " + level.getDisplayName() + ", "
				+ getAge() + " tuổi, quê " + getHometown() + ", dự kiến tốt nghiệp năm " + getExpectedGraduationYear());
	}
}
