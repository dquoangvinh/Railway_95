package com.vti.entity.sort;

public class SelectionSort extends SequenceNumber implements Sort {
	public SelectionSort(int n) {
		super(n);
	}

	@Override
	public void Sort() {
		for (int i = 0; i < numbers.length - 1; i++) {
			int minIndex = i;
			for (int j = i + 1; j < numbers.length; j++) {
				if (numbers[j] < numbers[minIndex]) {
					minIndex = j;
				}
			}
			swap(i, minIndex);
		}
	}
}
