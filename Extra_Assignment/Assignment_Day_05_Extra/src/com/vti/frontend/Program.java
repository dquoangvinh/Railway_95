package com.vti.frontend;

import com.vti.entity.employee.BonusEmployee;
import com.vti.entity.sort.InsertSort;
import com.vti.entity.sort.QuickSort;
import com.vti.entity.sort.SelectionSort;
import com.vti.entity.sort.SequenceNumber;
import com.vti.entity.sort.Sort;

public class Program {
	public static void main(String[] args) {
		System.out.println("=== Kế thừa (MyOwnAutoShop) ===");
		MyOwnAutoShop.main(args);

		System.out.println("=== Interface Sort ===");
		SequenceNumber[] sequences = { new QuickSort(5), new SelectionSort(5), new InsertSort(5) };
		for (SequenceNumber sequence : sequences) {
			System.out.println("Nhập dãy cho " + sequence.getClass().getSimpleName() + ":");
			sequence.input();
			((Sort) sequence).Sort();
			sequence.print();
		}

		System.out.println("=== Abstract class ===");
		System.out.println(BonusEmployee.describeNormalEmployee("Nguyễn Văn A", "Hà Nội", 120_000_000));
		BonusEmployee bonusEmployee = new BonusEmployee("Trần Thị B", "Hà Đông", 120_000_000, 2_000_000);
		System.out.println(bonusEmployee.getName() + " (" + bonusEmployee.getAddress() + ") - lương tháng: "
				+ bonusEmployee.getMonthlySalary());
	}
}
