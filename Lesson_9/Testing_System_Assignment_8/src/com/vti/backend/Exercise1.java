package com.vti.backend;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.TreeSet;

import com.vti.entity.collection.Student;

// Exercise 1: Collection
public class Exercise1 {

	private static List<Student> createStudents() {
		List<Student> students = new ArrayList<>();
		students.add(new Student("Nguyễn Văn A"));
		students.add(new Student("Nguyễn Văn B"));
		students.add(new Student("Nguyễn Văn A")); // 3 student trùng tên
		students.add(new Student("Nguyễn Văn C"));
		students.add(new Student("Nguyễn Văn A"));
		students.add(new Student("Nguyễn Văn D"));
		return students;
	}

	// Question 1: List
	public void question1() {
		List<Student> students = createStudents();
		System.out.println("a) Tổng số phần tử: " + students.size());
		System.out.println("b) Phần tử thứ 4: " + students.get(3));
		System.out.println("c) Phần tử đầu: " + students.get(0) + ", phần tử cuối: " + students.get(students.size() - 1));
		students.add(0, new Student("Student đầu"));
		System.out.println("d) Thêm vào đầu: " + students.get(0));
		students.add(new Student("Student cuối"));
		System.out.println("e) Thêm vào cuối: " + students.get(students.size() - 1));
		Collections.reverse(students);
		System.out.println("f) Sau khi đảo ngược: " + students);
		System.out.println("g) Tìm id = 3: " + findById(students, 3));
		System.out.println("h) Tìm name = Nguyễn Văn A: " + findByName(students, "Nguyễn Văn A"));
		System.out.println("i) Các student trùng tên: " + findDuplicateNames(students));
		Student student2 = findById(students, 2);
		if (student2 != null) {
			student2.setName(null);
		}
		System.out.println("j) Sau khi xóa name của id = 2: " + findById(students, 2));
		students.removeIf(student -> student.getId() == 5);
		System.out.println("k) Sau khi delete id = 5: " + students);
		List<Student> studentCopies = new ArrayList<>(students);
		System.out.println("l) studentCopies: " + studentCopies);
	}

	// g
	public Student findById(Iterable<Student> students, int id) {
		for (Student student : students) {
			if (student.getId() == id) {
				return student;
			}
		}
		return null;
	}

	// h
	public List<Student> findByName(Iterable<Student> students, String name) {
		List<Student> result = new ArrayList<>();
		for (Student student : students) {
			if (name.equals(student.getName())) {
				result.add(student);
			}
		}
		return result;
	}

	// i
	public List<Student> findDuplicateNames(Iterable<Student> students) {
		Map<String, Integer> nameCount = new HashMap<>();
		for (Student student : students) {
			nameCount.merge(String.valueOf(student.getName()), 1, Integer::sum);
		}
		List<Student> result = new ArrayList<>();
		for (Student student : students) {
			if (nameCount.get(String.valueOf(student.getName())) > 1) {
				result.add(student);
			}
		}
		return result;
	}

	// Question 2: Stack & Queue
	private static final String[] ARRIVALS = { "Nguyễn Văn Nam", "Nguyễn Văn Huyên", "Trần Văn Nam", "Nguyễn Văn A" };

	// a) Stack là LIFO: push từ người tới muộn nhất -> sớm nhất, pop ra sẽ được sớm nhất -> muộn nhất
	public void printEarliestToLatestUsingStack() {
		Stack<String> stack = new Stack<>();
		for (int i = ARRIVALS.length - 1; i >= 0; i--) {
			stack.push(ARRIVALS[i]);
		}
		System.out.print("a) Sớm nhất -> muộn nhất: ");
		while (!stack.isEmpty()) {
			System.out.print(stack.pop() + (stack.isEmpty() ? "" : ", "));
		}
		System.out.println();
	}

	// b) Queue là FIFO: offer từ người tới muộn nhất -> sớm nhất, poll ra sẽ được muộn nhất -> sớm nhất
	public void printLatestToEarliestUsingQueue() {
		Queue<String> queue = new LinkedList<>();
		for (int i = ARRIVALS.length - 1; i >= 0; i--) {
			queue.offer(ARRIVALS[i]);
		}
		System.out.print("b) Muộn nhất -> sớm nhất: ");
		while (!queue.isEmpty()) {
			System.out.print(queue.poll() + (queue.isEmpty() ? "" : ", "));
		}
		System.out.println();
	}

	// Question 3: Set (Set không có index nên không có các ý lấy theo vị trí, thêm vào đầu, đảo ngược)
	public void question3() {
		Set<Student> students = new LinkedHashSet<>(createStudents());
		System.out.println("a) Tổng số phần tử: " + students.size());
		Student first = students.iterator().next();
		System.out.println("c) Phần tử đầu (theo thứ tự thêm vào): " + first);
		students.add(new Student("Student mới"));
		System.out.println("e) Sau khi thêm: " + students.size() + " phần tử");
		System.out.println("   Thêm lại 1 student đã có (cùng id) -> add trả về " + students.add(first)
				+ ", Set không chứa phần tử trùng");
		Student target = findById(students, first.getId() + 2);
		System.out.println("g) Tìm theo id = " + (first.getId() + 2) + ": " + target);
		System.out.println("h) Tìm theo name = Nguyễn Văn A: " + findByName(students, "Nguyễn Văn A"));
		System.out.println("i) Các student trùng tên: " + findDuplicateNames(students));
		Student second = findById(students, first.getId() + 1);
		if (second != null) {
			second.setName(null); // name không nằm trong equals/hashCode nên sửa được khi đang ở trong Set
		}
		System.out.println("j) Xóa name của id = " + (first.getId() + 1) + ": " + second);
		int deleteId = first.getId() + 4;
		students.removeIf(student -> student.getId() == deleteId);
		System.out.println("k) Sau khi delete id = " + deleteId + ": " + students);
		Set<Student> studentCopies = new LinkedHashSet<>(students);
		System.out.println("l) studentCopies: " + studentCopies);
	}

	// Question 4: name không trùng nhau
	public void question4() {
		Set<String> names = new HashSet<>();
		for (Student student : createStudents()) {
			names.add(student.getName());
		}
		System.out.println("Question 4 - Tên không trùng: " + names);
	}

	// Question 5: name không trùng nhau và sắp xếp theo name
	public void question5() {
		Set<String> names = new TreeSet<>();
		for (Student student : createStudents()) {
			names.add(student.getName());
		}
		System.out.println("Question 5 - Tên không trùng, sắp xếp: " + names);
	}

	// Question 6 + 7: Map key = id, value = name
	public void question6And7() {
		Map<Integer, String> students = new HashMap<>();
		students.put(1, "Nguyễn Văn C");
		students.put(2, "Nguyễn Văn A");
		students.put(3, "Trần Văn B");
		students.put(4, "Nguyễn Văn B");
		System.out.println("a) Keys: " + students.keySet());
		System.out.println("b) Values: " + students.values());
		List<Map.Entry<Integer, String>> entries = new ArrayList<>(students.entrySet());
		entries.sort(Map.Entry.comparingByValue(Comparator.naturalOrder()));
		System.out.println("c) Sắp xếp theo tên: " + entries);
		Set<Map.Entry<Integer, String>> set = students.entrySet();
		System.out.println("d) Chuyển map sang set: " + set);
	}

	public void question2() {
		printEarliestToLatestUsingStack();
		printLatestToEarliestUsingQueue();
	}
}
