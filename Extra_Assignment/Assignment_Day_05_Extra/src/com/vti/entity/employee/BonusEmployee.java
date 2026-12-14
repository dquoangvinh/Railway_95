package com.vti.entity.employee;

// Exercise 2: Abstract class - cả 3 class nằm chung file BonusEmployee.java,
// chỉ BonusEmployee là public (Java chỉ cho 1 class public trong 1 file, trùng tên file)
abstract class Employee {
	private String name, address;
	protected int basicSalary; // lương cơ bản hàng năm

	public String getName() {
		return name;
	}

	public String getAddress() {
		return address;
	}

	public int getBasicSalary() {
		return basicSalary;
	}

	public void setAddress(String add) {
		address = add;
	}

	public void setName(String nm) {
		name = nm;
	}

	public void setBasicSalary(int sal) {
		basicSalary = sal;
	}

	public abstract int getMonthlySalary();
}

// a) NormalEmployee: lương tháng = lương cơ bản năm / 12 (đã bỏ public theo yêu cầu b)
class NormalEmployee extends Employee {
	@Override
	public int getMonthlySalary() {
		return basicSalary / 12;
	}
}

// b) BonusEmployee: lương tháng = lương cơ bản năm / 12 + bonus hàng tháng
public final class BonusEmployee extends Employee {
	private int monthlyBonus;

	public BonusEmployee(String name, String address, int basicSalary, int monthlyBonus) {
		setName(name);
		setAddress(address);
		setBasicSalary(basicSalary);
		this.monthlyBonus = monthlyBonus;
	}

	@Override
	public int getMonthlySalary() {
		return basicSalary / 12 + monthlyBonus;
	}

	// Tạo NormalEmployee (class không public nên tạo qua method này để demo được từ package khác)
	public static String describeNormalEmployee(String name, String address, int basicSalary) {
		NormalEmployee employee = new NormalEmployee();
		employee.setName(name);
		employee.setAddress(address);
		employee.setBasicSalary(basicSalary);
		return employee.getName() + " (" + employee.getAddress() + ") - lương tháng: " + employee.getMonthlySalary();
	}
}
