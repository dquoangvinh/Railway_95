package com.vti.backend;

import com.vti.entity.generic.Employee;
import com.vti.entity.generic.MyMap;
import com.vti.entity.generic.Phone;
import com.vti.entity.generic.Staff;
import com.vti.entity.generic.Student;

// Exercise 3: Generic
public class Exercise3 {

	// Question 1
	public void question1() {
		System.out.println(new Student<>(1, "Student id int"));
		System.out.println(new Student<>(2.5f, "Student id float"));
		System.out.println(new Student<>(3.75, "Student id double"));
	}

	// Question 2
	public <T> void print(T a) {
		System.out.println(a);
	}

	// Question 4
	public <E> void printArray(E[] array) {
		for (E element : array) {
			System.out.print(element + " ");
		}
		System.out.println();
	}

	public void question2And4() {
		print(new Student<>(1, "Nguyễn Văn A"));
		print(4);
		print(4.0);
		printArray(new Integer[] { 1, 2, 3 });
		printArray(new Float[] { 1.5f, 2.5f });
		printArray(new Long[] { 10L, 20L });
		printArray(new Double[] { 1.25, 2.25 });
	}

	// Question 5
	public void question5() {
		Employee<Integer> intEmployee = new Employee<>(1, "Employee int", new Integer[] { 1000, 1200, 1500 });
		Employee<Float> floatEmployee = new Employee<>(2, "Employee float", new Float[] { 1000.5f, 1200.5f });
		Employee<Double> doubleEmployee = new Employee<>(3, "Employee double", new Double[] { 1000.25, 1300.75 });
		for (Employee<?> employee : java.util.List.of(intEmployee, floatEmployee, doubleEmployee)) {
			employee.printInfo();
			employee.printLastSalary();
		}
	}

	// Question 6, 7, 8
	public void question6To8() {
		MyMap<String, String> student = new MyMap<>("SV001", "Nguyễn Văn A");
		System.out.println("Q6: mã SV = " + student.getKey() + ", tên = " + student.getValue());

		Phone<String> phoneByEmail = new Phone<>("a@gmail.com", "0901234567");
		Phone<Integer> phoneByIndex = new Phone<>(1, "0912345678");
		Phone<String> phoneByName = new Phone<>("Nguyễn Văn A", "0987654321");
		System.out.println("Q7a: " + phoneByEmail.getKey() + " -> " + phoneByEmail.getPhoneNumber());
		System.out.println("Q7b: " + phoneByIndex.getKey() + " -> " + phoneByIndex.getPhoneNumber());
		System.out.println("Q7c: " + phoneByName.getKey() + " -> " + phoneByName.getPhoneNumber());

		Staff<Integer> staffInt = new Staff<>(1, "Staff id int");
		Staff<Long> staffLong = new Staff<>(10_000_000_000L, "Staff id long");
		System.out.println("Q8: " + staffInt.getId() + " - " + staffInt.getName());
		System.out.println("Q8: " + staffLong.getId() + " - " + staffLong.getName());
	}
}
