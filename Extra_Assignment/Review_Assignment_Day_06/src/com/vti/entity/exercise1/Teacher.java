package com.vti.entity.exercise1;

public class Teacher extends Person {
	private final double salary;
	private final String degree;

	public Teacher(String id, String name, int age, String hometown, String phone, double salary, String degree) {
		super(id, name, age, hometown, phone);
		this.salary = salary;
		this.degree = degree;
	}

	public void teach(CreditClass creditClass) {
		System.out.println(degree + " " + getName() + " đang dạy lớp " + creditClass.getName() + " ("
				+ creditClass.getSubject().getName() + ").");
	}

	// Giáo viên chấm điểm cho sinh viên trong lớp mình dạy
	public void grade(CreditClass creditClass, Student student, double score) {
		if (creditClass.getTeacher() != this) {
			throw new IllegalStateException(getName() + " không dạy lớp " + creditClass.getName());
		}
		if (score < 0 || score > 10) {
			throw new IllegalArgumentException("Điểm phải từ 0 tới 10");
		}
		student.receiveScore(creditClass.getSubject(), score);
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public void introduce() {
		System.out.println("Giáo viên " + degree + " " + getName() + ", " + getAge() + " tuổi, quê " + getHometown()
				+ ", lương " + String.format("%,.0f", salary));
	}
}
