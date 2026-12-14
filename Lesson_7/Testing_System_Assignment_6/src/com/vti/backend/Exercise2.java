package com.vti.backend;

import com.vti.entity.Account;
import com.vti.entity.Department;
import com.vti.entity.Group;
import com.vti.entity.Position;
import com.vti.utils.ScannerUtils;

public class Exercise2 {
	private final ScannerUtils scannerUtils = new ScannerUtils();

	// Question 1 + Question 2
	public void question1And2() {
		float result = divide(7, 0);
		System.out.println("result = " + result);
	}

	public float divide(int a, int b) {
		try {
			return a / b;
		} catch (ArithmeticException e) {
			// Question 1: chia cho 0 thì in ra "cannot divide 0"
			System.out.println("cannot divide 0");
			return 0;
		} finally {
			// Question 2: dù lỗi hay không cũng in ra "divide completed!"
			System.out.println("divide completed!");
		}
	}

	// Question 3: xử lý exception và in ra thông tin lỗi
	public void question3() {
		int[] numbers = { 1, 2, 3 };
		try {
			System.out.println(numbers[10]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Exception: " + e.getClass().getName());
			System.out.println("Message: " + e.getMessage());
		}
	}

	// Question 4
	private final Department[] departments = { new Department(1, "Sale"), new Department(2, "Marketing"),
			new Department(3, "Technical") };

	public void getIndex(int index) {
		try {
			System.out.println(departments[index]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Cannot find department.");
		}
	}

	// Question 5: nhập 1 lần, nhập sai thì in thông báo và trả về -1
	public int inputAge() {
		System.out.print("Nhập tuổi: ");
		try {
			int age = Integer.parseInt(scannerUtils.inputString());
			if (age < 0) {
				System.out.println("Wrong inputing! The age must be greater than 0, please input again.");
				return -1;
			}
			return age;
		} catch (NumberFormatException e) {
			System.out.println("wrong inputing! Please input an age as int, input again.");
			return -1;
		}
	}

	// Question 6: nhập sai thì báo lỗi và yêu cầu nhập lại tới khi đúng
	public int inputAgeUntilValid() {
		while (true) {
			System.out.print("Nhập tuổi: ");
			try {
				int age = Integer.parseInt(scannerUtils.inputString());
				if (age < 0) {
					System.out.println("Wrong inputing! The age must be greater than 0, please input again.");
					continue;
				}
				return age;
			} catch (NumberFormatException e) {
				System.out.println("wrong inputing! Please input an age as int, input again.");
			}
		}
	}

	// Question 7 + Question 8: demo ScannerUtils
	public void question7And8() {
		System.out.print("Nhập 1 số int: ");
		int intNumber = scannerUtils.inputInt("Phải nhập số int, mời nhập lại: ");
		System.out.print("Nhập 1 số float: ");
		float floatNumber = scannerUtils.inputFloat("Phải nhập số float, mời nhập lại: ");
		System.out.print("Nhập 1 số double: ");
		double doubleNumber = scannerUtils.inputDouble("Phải nhập số double, mời nhập lại: ");
		System.out.print("Nhập 1 chuỗi: ");
		String text = scannerUtils.inputString();
		System.out.println("int = " + intNumber + ", float = " + floatNumber + ", double = " + doubleNumber
				+ ", string = " + text);
	}

	// Question 9
	public void question9() {
		Department department = new Department();
		Position position = new Position();
		System.out.println(department);
		System.out.println(position);
	}

	// Question 10
	public void question10() {
		Group group = new Group();
		System.out.println(group);
	}

	// Question 11 + Question 12
	public void question11And12() {
		Account account = new Account();
		System.out.println(account);
	}
}
