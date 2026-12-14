package com.vti.entity.generic;

// Exercise 4 - Question 4: làm việc được với int, long, double
// Số nguyên (int, long) thì tính bằng long để không mất độ chính xác, số thực thì tính bằng double
public class MyMath<T extends Number> {

	// a, b, c: dùng optional parameter (varargs) để tính tổng 2, 3, 4 số
	@SafeVarargs
	public final Number sum(T... numbers) {
		if (isAllInteger(numbers)) {
			long total = 0;
			for (T number : numbers) {
				total += number.longValue();
			}
			return total;
		}
		double total = 0;
		for (T number : numbers) {
			total += number.doubleValue();
		}
		return total;
	}

	// d
	@SuppressWarnings("unchecked")
	public Number subtract(T a, T b) {
		if (isAllInteger(a, b)) {
			return a.longValue() - b.longValue();
		}
		return a.doubleValue() - b.doubleValue();
	}

	// e
	public double power(T a, T b) {
		return Math.pow(a.doubleValue(), b.doubleValue());
	}

	@SuppressWarnings("unchecked")
	private boolean isAllInteger(T... numbers) {
		for (T number : numbers) {
			if (!(number instanceof Integer || number instanceof Long || number instanceof Short
					|| number instanceof Byte)) {
				return false;
			}
		}
		return true;
	}
}
