package com.vti.backend;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.vti.utils.ScannerUtils;

public class Exercise2 {

	// ===== Các hàm xử lý (không nhập xuất) =====

	public static Map<Double, Integer> countOccurrences(double[] array) {
		Map<Double, Integer> counts = new LinkedHashMap<>();
		for (double value : array) {
			counts.merge(value, 1, Integer::sum);
		}
		return counts;
	}

	public static List<Double> elementsAppearing(double[] array, int times) {
		List<Double> result = new ArrayList<>();
		for (Map.Entry<Double, Integer> entry : countOccurrences(array).entrySet()) {
			if (entry.getValue() == times) {
				result.add(entry.getKey());
			}
		}
		return result;
	}

	public static int sumOfDigits(long number) {
		number = Math.abs(number);
		int sum = 0;
		while (number > 0) {
			sum += (int) (number % 10);
			number /= 10;
		}
		return sum;
	}

	public static List<Long> primeFactors(long number) {
		List<Long> factors = new ArrayList<>();
		for (long i = 2; i * i <= number; i++) {
			while (number % i == 0) {
				factors.add(i);
				number /= i;
			}
		}
		if (number > 1) {
			factors.add(number);
		}
		return factors;
	}

	public static boolean isPrime(long number) {
		if (number < 2) {
			return false;
		}
		for (long i = 2; i * i <= number; i++) {
			if (number % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static List<Integer> primesLessThan(int n) {
		List<Integer> primes = new ArrayList<>();
		for (int i = 2; i < n; i++) {
			if (isPrime(i)) {
				primes.add(i);
			}
		}
		return primes;
	}

	public static List<Integer> firstPrimes(int n) {
		List<Integer> primes = new ArrayList<>();
		for (int i = 2; primes.size() < n; i++) {
			if (isPrime(i)) {
				primes.add(i);
			}
		}
		return primes;
	}

	public static long gcd(long a, long b) {
		while (b != 0) {
			long temp = a % b;
			a = b;
			b = temp;
		}
		return a;
	}

	public static long lcm(long a, long b) {
		return a == 0 || b == 0 ? 0 : a / gcd(a, b) * b;
	}

	// F0 = 1, F1 = 1, Fn = Fn-1 + Fn-2
	public static long fibonacci(int n) {
		long previous = 1;
		long current = 1;
		for (int i = 2; i <= n; i++) {
			long next = previous + current;
			previous = current;
			current = next;
		}
		return current;
	}

	public static boolean isPalindrome(long number) {
		String text = String.valueOf(number);
		return new StringBuilder(text).reverse().toString().equals(text);
	}

	public static List<Integer> palindromesWithDigits(int digits) {
		List<Integer> result = new ArrayList<>();
		int from = (int) Math.pow(10, digits - 1);
		int to = (int) Math.pow(10, digits) - 1;
		for (int i = from; i <= to; i++) {
			if (isPalindrome(i)) {
				result.add(i);
			}
		}
		return result;
	}

	public static List<int[]> permutations(int n) {
		List<int[]> result = new ArrayList<>();
		int[] current = new int[n];
		boolean[] used = new boolean[n + 1];
		permute(0, n, current, used, result);
		return result;
	}

	private static void permute(int position, int n, int[] current, boolean[] used, List<int[]> result) {
		if (position == n) {
			result.add(current.clone());
			return;
		}
		for (int value = 1; value <= n; value++) {
			if (!used[value]) {
				used[value] = true;
				current[position] = value;
				permute(position + 1, n, current, used, result);
				used[value] = false;
			}
		}
	}

	// Gộp 2 dãy đã tăng dần thành 1 dãy tăng dần (merge)
	public static double[] mergeSorted(double[] a, double[] b) {
		double[] c = new double[a.length + b.length];
		int i = 0;
		int j = 0;
		int k = 0;
		while (i < a.length && j < b.length) {
			c[k++] = a[i] <= b[j] ? a[i++] : b[j++];
		}
		while (i < a.length) {
			c[k++] = a[i++];
		}
		while (j < b.length) {
			c[k++] = b[j++];
		}
		return c;
	}

	public static boolean isAscending(double[] array) {
		for (int i = 1; i < array.length; i++) {
			if (array[i] < array[i - 1]) {
				return false;
			}
		}
		return true;
	}

	// Không đổi chỗ phần tử, không dùng mảng số thực khác: sắp xếp mảng chỉ số (int[])
	public static int[] ascendingIndexes(double[] array) {
		int[] indexes = new int[array.length];
		for (int i = 0; i < indexes.length; i++) {
			indexes[i] = i;
		}
		for (int i = 0; i < indexes.length - 1; i++) {
			for (int j = i + 1; j < indexes.length; j++) {
				if (array[indexes[j]] < array[indexes[i]]) {
					int temp = indexes[i];
					indexes[i] = indexes[j];
					indexes[j] = temp;
				}
			}
		}
		return indexes;
	}

	public static List<Long> primeFibonacciLessThan(long n) {
		List<Long> result = new ArrayList<>();
		long previous = 1;
		long current = 1;
		if (current < n && isPrime(current)) {
			result.add(current);
		}
		while (true) {
			long next = previous + current;
			if (next >= n) {
				break;
			}
			if (isPrime(next)) {
				result.add(next);
			}
			previous = current;
			current = next;
		}
		return result;
	}

	public static List<Long> divisors(long n) {
		List<Long> result = new ArrayList<>();
		for (long i = 1; i <= n; i++) {
			if (n % i == 0) {
				result.add(i);
			}
		}
		return result;
	}

	// 7 chữ số, là số nguyên tố, là số thuận nghịch, tổng các chữ số cũng là số thuận nghịch
	public static List<Integer> specialSevenDigitNumbers() {
		List<Integer> result = new ArrayList<>();
		for (int number : palindromesWithDigits(7)) {
			if (isPalindrome(sumOfDigits(number)) && isPrime(number)) {
				result.add(number);
			}
		}
		return result;
	}

	public static String normalize(String text) {
		StringBuilder builder = new StringBuilder();
		for (String word : text.trim().split("\\s+")) {
			if (word.isEmpty()) {
				continue;
			}
			if (builder.length() > 0) {
				builder.append(' ');
			}
			builder.append(word.substring(0, 1).toUpperCase()).append(word.substring(1).toLowerCase());
		}
		return builder.toString();
	}

	// ===== Các Question (nhập xuất) =====

	public void question1() {
		double[] array = ScannerUtils.inputDoubleArray("a");
		System.out.println("Các phần tử xuất hiện đúng 1 lần: " + elementsAppearing(array, 1));
	}

	public void question2() {
		double[] array = ScannerUtils.inputDoubleArray("a");
		System.out.println("Các phần tử xuất hiện đúng 2 lần: " + elementsAppearing(array, 2));
	}

	public void question3() {
		double[] array = ScannerUtils.inputDoubleArray("a");
		countOccurrences(array).forEach((value, count) -> System.out.println(value + " xuất hiện " + count + " lần"));
	}

	public void question4() {
		long number = ScannerUtils.inputLong("Nhập số nguyên: ");
		System.out.println("Tổng các chữ số: " + sumOfDigits(number));
	}

	public void question5() {
		long number = ScannerUtils.inputIntInRange("Nhập số nguyên >= 2: ", 2, Integer.MAX_VALUE);
		System.out.println(number + " = " + joinFactors(primeFactors(number)));
	}

	public void question6() {
		int n = ScannerUtils.inputIntInRange("Nhập n: ", 0, 10_000_000);
		System.out.println("Các số nguyên tố nhỏ hơn " + n + ": " + primesLessThan(n));
	}

	public void question7() {
		int n = ScannerUtils.inputIntInRange("Nhập n: ", 0, 100_000);
		System.out.println(n + " số nguyên tố đầu tiên: " + firstPrimes(n));
	}

	public void question8() {
		long a = ScannerUtils.inputIntInRange("Nhập số tự nhiên a: ", 0, Integer.MAX_VALUE);
		long b = ScannerUtils.inputIntInRange("Nhập số tự nhiên b: ", 0, Integer.MAX_VALUE);
		System.out.println("UCLN = " + gcd(a, b) + ", BCNN = " + lcm(a, b));
	}

	public void question9() {
		int n = ScannerUtils.inputIntInRange("Nhập n (0 - 90): ", 0, 90);
		System.out.println("F" + n + " = " + fibonacci(n));
	}

	public void question10() {
		List<Integer> palindromes = palindromesWithDigits(6);
		System.out.println("Có " + palindromes.size() + " số thuận nghịch có 6 chữ số:");
		printInRows(palindromes, 15);
	}

	public void question11() {
		int n = ScannerUtils.inputIntInRange("Nhập n (1 - 8): ", 1, 8);
		List<int[]> result = permutations(n);
		for (int[] permutation : result) {
			System.out.println(Arrays.toString(permutation));
		}
		System.out.println("Tổng số hoán vị: " + result.size());
	}

	public void question12() {
		double[] a = inputAscendingArray("a");
		double[] b = inputAscendingArray("b");
		System.out.println("Dãy c: " + Arrays.toString(mergeSorted(a, b)));
	}

	public void question13() {
		double[] array = ScannerUtils.inputDoubleArray("a");
		StringBuilder builder = new StringBuilder("Dãy tăng dần: ");
		for (int index : ascendingIndexes(array)) {
			builder.append(array[index]).append(' ');
		}
		System.out.println(builder.toString().trim());
		System.out.println("Dãy gốc không bị đổi chỗ: " + Arrays.toString(array));
	}

	public void question14() {
		long n = ScannerUtils.inputLong("Nhập số tự nhiên n: ");
		System.out.println("Số Fibonacci nhỏ hơn " + n + " là số nguyên tố: " + primeFibonacciLessThan(n));
	}

	public void question15() {
		long n = ScannerUtils.inputIntInRange("Nhập số nguyên dương n: ", 1, Integer.MAX_VALUE);
		System.out.println("a) Tổng các chữ số: " + sumOfDigits(n));
		System.out.println("b) " + n + " = " + (n == 1 ? "1" : joinFactors(primeFactors(n))));
	}

	public void question16() {
		long n = ScannerUtils.inputIntInRange("Nhập số nguyên dương n: ", 1, 100_000_000);
		List<Long> divisors = divisors(n);
		System.out.println("a) Các ước số: " + divisors + " - có " + divisors.size() + " ước số");
		List<Long> primeDivisors = new ArrayList<>();
		for (long divisor : divisors) {
			if (isPrime(divisor)) {
				primeDivisors.add(divisor);
			}
		}
		System.out.println("b) Các ước số nguyên tố: " + primeDivisors);
	}

	public void question17() {
		List<Integer> numbers = specialSevenDigitNumbers();
		System.out.println("Có " + numbers.size() + " số thỏa mãn:");
		printInRows(numbers, 10);
	}

	// Question 18 và Question 19 có đề giống hệt nhau
	public void question18And19() {
		int n = ScannerUtils.inputIntInRange("Nhập số phần tử n: ", 1, 1000);
		int[] array = new int[n];
		for (int i = 0; i < n; i++) {
			array[i] = ScannerUtils.inputIntInRange("A[" + i + "] (1 - 99) = ", 1, 99);
		}
		int maxIndex = 0;
		for (int i = 1; i < n; i++) {
			if (array[i] > array[maxIndex]) {
				maxIndex = i;
			}
		}
		int secondIndex = -1;
		for (int i = 0; i < n; i++) {
			if (array[i] < array[maxIndex] && (secondIndex == -1 || array[i] > array[secondIndex])) {
				secondIndex = i;
			}
		}
		System.out.println("a) Lớn nhất: " + array[maxIndex] + " ở chỉ số " + maxIndex);
		System.out.println(secondIndex == -1 ? "   Không có phần tử lớn thứ 2 (các phần tử bằng nhau)"
				: "   Lớn thứ 2: " + array[secondIndex] + " ở chỉ số " + secondIndex);
		int[] sorted = sortDescending(array);
		System.out.println("b) Giảm dần: " + Arrays.toString(sorted));
		int x = ScannerUtils.inputInt("c) Nhập x: ");
		System.out.println("   Sau khi chèn x: " + Arrays.toString(insertDescending(sorted, x)));
	}

	public static int[] sortDescending(int[] array) {
		int[] sorted = array.clone();
		for (int i = 0; i < sorted.length - 1; i++) {
			for (int j = i + 1; j < sorted.length; j++) {
				if (sorted[j] > sorted[i]) {
					int temp = sorted[i];
					sorted[i] = sorted[j];
					sorted[j] = temp;
				}
			}
		}
		return sorted;
	}

	public static int[] insertDescending(int[] sortedDescending, int x) {
		int[] result = new int[sortedDescending.length + 1];
		int position = 0;
		while (position < sortedDescending.length && sortedDescending[position] >= x) {
			position++;
		}
		System.arraycopy(sortedDescending, 0, result, 0, position);
		result[position] = x;
		System.arraycopy(sortedDescending, position, result, position + 1, sortedDescending.length - position);
		return result;
	}

	public void question20() {
		System.out.println("Xâu chuẩn hóa: \"" + normalize(ScannerUtils.inputString("Nhập xâu: ")) + "\"");
	}

	public void question21() {
		String text = ScannerUtils.inputString("Nhập xâu: ");
		String[] words = text.trim().split("\\s+");
		int longestIndex = 0;
		for (int i = 1; i < words.length; i++) {
			if (words[i].length() > words[longestIndex].length()) {
				longestIndex = i;
			}
		}
		String longest = words[longestIndex];
		System.out.println("a) Từ dài nhất: " + longest);
		System.out.println("b) Là từ thứ " + (longestIndex + 1) + ", bắt đầu ở vị trí (index) " + text.indexOf(longest)
				+ " trong xâu");
	}

	private static double[] inputAscendingArray(String name) {
		while (true) {
			double[] array = ScannerUtils.inputDoubleArray(name);
			if (isAscending(array)) {
				return array;
			}
			System.out.println("Dãy " + name + " phải được sắp xếp tăng dần, mời nhập lại!");
		}
	}

	private static String joinFactors(List<Long> factors) {
		StringBuilder builder = new StringBuilder();
		for (long factor : factors) {
			if (builder.length() > 0) {
				builder.append(" x ");
			}
			builder.append(factor);
		}
		return builder.toString();
	}

	private static void printInRows(List<Integer> numbers, int perRow) {
		for (int i = 0; i < numbers.size(); i++) {
			System.out.print(numbers.get(i) + ((i + 1) % perRow == 0 || i == numbers.size() - 1 ? "\n" : " "));
		}
	}
}
