package com.vti.backend;

import java.util.Arrays;

import com.vti.utils.ScannerUtils;

public class Exercise4 {

	// Question 1
	public void question1() {
		double[] array = ScannerUtils.inputDoubleArray("a");
		double sum = 0;
		double negativeSum = 0;
		double positiveSum = 0;
		double evenPositionSum = 0;
		double oddPositionSum = 0;
		for (int i = 0; i < array.length; i++) {
			sum += array[i];
			if (array[i] < 0) {
				negativeSum += array[i];
			} else if (array[i] > 0) {
				positiveSum += array[i];
			}
			if (i % 2 == 0) {
				evenPositionSum += array[i];
			} else {
				oddPositionSum += array[i];
			}
		}
		System.out.println("Tổng dãy: " + sum);
		System.out.println("Trung bình dãy: " + sum / array.length);
		System.out.println("Tổng các số âm: " + negativeSum + ", tổng các số dương: " + positiveSum);
		System.out.println("Tổng ở vị trí chẵn (index 0, 2, ...): " + evenPositionSum
				+ ", tổng ở vị trí lẻ (index 1, 3, ...): " + oddPositionSum);
	}

	// Question 2
	public static int indexOf(double[] array, double x) {
		for (int i = 0; i < array.length; i++) {
			if (array[i] == x) {
				return i;
			}
		}
		return -1;
	}

	public void question2() {
		double[] array = ScannerUtils.inputDoubleArray("a");
		double x = ScannerUtils.inputDouble("Nhập x: ");
		int index = indexOf(array, x);
		System.out.println(index == -1 ? x + " không có trong dãy" : x + " xuất hiện đầu tiên ở vị trí (index) " + index);
	}

	// Question 3
	public void question3() {
		int[][] matrix = new int[4][4];
		for (int i = 0; i < 16; i++) {
			matrix[i / 4][i % 4] = ScannerUtils.inputInt("Nhập số thứ " + (i + 1) + ": ");
		}
		for (int[] row : matrix) {
			for (int value : row) {
				System.out.printf("%6d", value);
			}
			System.out.println();
		}
	}

	// Question 4
	public void question4() {
		double[] array = ScannerUtils.inputDoubleArray("a");
		printSorted(array);
	}

	// Question 5: nhập từng phần tử theo đúng thứ tự đề bài rồi sắp xếp
	public static final int[] EXPECTED = { 10, 20, 90, 50, 100, 60, 30, 80, 70, 40 };

	public void question5() {
		double[] array = new double[EXPECTED.length];
		for (int i = 0; i < EXPECTED.length; i++) {
			while (true) {
				int value = ScannerUtils.inputInt("Nhập phần tử thứ " + (i + 1) + " (theo đề là " + EXPECTED[i] + "): ");
				if (value == EXPECTED[i]) {
					array[i] = value;
					break;
				}
				System.out.println("Phải nhập đúng thứ tự như đề bài!");
			}
		}
		printSorted(array);
	}

	private static void printSorted(double[] array) {
		double[] ascending = array.clone();
		Arrays.sort(ascending);
		double[] descending = new double[ascending.length];
		for (int i = 0; i < ascending.length; i++) {
			descending[i] = ascending[ascending.length - 1 - i];
		}
		System.out.println("Tăng dần: " + Arrays.toString(ascending));
		System.out.println("Giảm dần: " + Arrays.toString(descending));
	}
}
