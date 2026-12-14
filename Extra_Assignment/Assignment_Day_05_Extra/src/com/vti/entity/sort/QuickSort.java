package com.vti.entity.sort;

public class QuickSort extends SequenceNumber implements Sort {
	public QuickSort(int n) {
		super(n);
	}

	@Override
	public void Sort() {
		quickSort(0, numbers.length - 1);
	}

	private void quickSort(int low, int high) {
		if (low >= high) {
			return;
		}
		int pivot = numbers[(low + high) / 2];
		int i = low;
		int j = high;
		while (i <= j) {
			while (numbers[i] < pivot) {
				i++;
			}
			while (numbers[j] > pivot) {
				j--;
			}
			if (i <= j) {
				swap(i, j);
				i++;
				j--;
			}
		}
		quickSort(low, j);
		quickSort(i, high);
	}
}
