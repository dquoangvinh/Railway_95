package com.vti.entity.sort;

import java.util.Arrays;
import java.util.Scanner;

// Exercise 1 (Interface) - a)
public class SequenceNumber {
	private static final Scanner SCANNER = new Scanner(System.in);

	protected int[] numbers;

	public SequenceNumber(int n) {
		numbers = new int[n];
	}

	public void input() {
		for (int i = 0; i < numbers.length; i++) {
			while (true) {
				System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
				try {
					numbers[i] = Integer.parseInt(SCANNER.nextLine().trim());
					break;
				} catch (NumberFormatException e) {
					System.out.println("Phải nhập số nguyên!");
				}
			}
		}
	}

	public void setNumbers(int... values) {
		numbers = values.clone();
	}

	public int[] getNumbers() {
		return numbers.clone();
	}

	public void print() {
		System.out.println(getClass().getSimpleName() + ": " + Arrays.toString(numbers));
	}

	protected void swap(int i, int j) {
		int temp = numbers[i];
		numbers[i] = numbers[j];
		numbers[j] = temp;
	}
}
