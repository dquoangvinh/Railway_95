package com.vti.backend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import com.vti.entity.exercise2.StudentRecord;

// Exercise 2: phần mềm quản lý điểm sinh viên
public class Exercise2 {
	public static final int STUDENT_COUNT = 10;
	public static final String[] LAST_NAMES = { "Nguyen", "Tran", "Le", "Pham", "Hoang", "Vu", "Dang" };
	public static final String[] MIDDLE_NAMES = { "Van", "Thi", "Duc", "Minh", "Thanh", "Hai", "Quang" };
	public static final String[] FIRST_NAMES = { "Anh", "Binh", "Chi", "Duong", "Giang", "Huy", "Nam" };
	public static final LocalDate MIN_BIRTH_DATE = LocalDate.of(1991, 2, 1);
	public static final LocalDate MAX_BIRTH_DATE = LocalDate.of(1991, 12, 31);
	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	// Mỗi môn: 1 SV điểm 8-10, 3 SV điểm 5-7, 3 SV điểm 3-4, 2 SV điểm 1-2, 1 SV điểm 0
	private static final int[][] SCORE_RULES = { { 1, 8, 10 }, { 3, 5, 7 }, { 3, 3, 4 }, { 2, 1, 2 }, { 1, 0, 0 } };

	private final Random random;

	public Exercise2(Random random) {
		this.random = random;
	}

	// Question 1: 10 tên đầy đủ khác nhau từng đôi một
	public List<String> createFullNames() {
		Set<String> names = new LinkedHashSet<>();
		while (names.size() < STUDENT_COUNT) {
			names.add(pick(LAST_NAMES) + " " + pick(MIDDLE_NAMES) + " " + pick(FIRST_NAMES));
		}
		return new ArrayList<>(names);
	}

	// Question 2: ID = "SV" + 7 số, duy nhất
	public List<String> createIds() {
		Set<String> ids = new LinkedHashSet<>();
		while (ids.size() < STUDENT_COUNT) {
			ids.add(String.format("SV%07d", random.nextInt(10_000_000)));
		}
		return new ArrayList<>(ids);
	}

	// Question 3: ngày sinh duy nhất trong khoảng 01/02/1991 - 31/12/1991
	public List<LocalDate> createBirthDates() {
		long days = ChronoUnit.DAYS.between(MIN_BIRTH_DATE, MAX_BIRTH_DATE) + 1;
		Set<LocalDate> dates = new LinkedHashSet<>();
		while (dates.size() < STUDENT_COUNT) {
			dates.add(MIN_BIRTH_DATE.plusDays(random.nextInt((int) days)));
		}
		return new ArrayList<>(dates);
	}

	public List<StudentRecord> createStudents() {
		List<String> names = createFullNames();
		List<String> ids = createIds();
		List<LocalDate> birthDates = createBirthDates();
		List<StudentRecord> students = new ArrayList<>();
		for (int i = 0; i < STUDENT_COUNT; i++) {
			students.add(new StudentRecord(ids.get(i), names.get(i), birthDates.get(i)));
		}
		return students;
	}

	// Question 5: tạo điểm cho từng môn theo phân bố của đề
	public void createScores(List<StudentRecord> students) {
		for (int subject = 0; subject < StudentRecord.SUBJECTS.length; subject++) {
			List<Integer> scores = new ArrayList<>();
			for (int[] rule : SCORE_RULES) {
				for (int i = 0; i < rule[0]; i++) {
					scores.add(rule[1] + random.nextInt(rule[2] - rule[1] + 1));
				}
			}
			Collections.shuffle(scores, random);
			for (int i = 0; i < students.size(); i++) {
				students.get(i).setScore(subject, scores.get(i));
			}
		}
	}

	// Question 6: sắp xếp theo điểm trung bình giảm dần, bằng điểm thì cùng hạng
	public List<StudentRecord> rank(List<StudentRecord> students) {
		List<StudentRecord> sorted = new ArrayList<>(students);
		sorted.sort(Comparator.comparingDouble(StudentRecord::getAverage).reversed());
		for (int i = 0; i < sorted.size(); i++) {
			boolean sameAsPrevious = i > 0 && sorted.get(i).getAverage() == sorted.get(i - 1).getAverage();
			sorted.get(i).setRank(sameAsPrevious ? sorted.get(i - 1).getRank() : i + 1);
		}
		return sorted;
	}

	// Question 4
	public void printInfo(List<StudentRecord> students) {
		System.out.printf("%-22s %-10s %-10s%n", "Full Name", "ID", "Date");
		System.out.println("-".repeat(44));
		for (StudentRecord student : students) {
			System.out.printf("%-22s %-10s %-10s%n", student.getFullName(), student.getId(),
					student.getBirthDate().format(DATE_FORMAT));
		}
	}

	// Question 6
	public void printScores(List<StudentRecord> students) {
		System.out.printf("%-22s %-10s %-10s %4s %4s %4s %4s %4s %5s %5s%n", "Full Name", "ID", "Date", "RA", "SD",
				"CP", "CUT", "FMT", "Avg", "Rank");
		System.out.println("-".repeat(85));
		for (StudentRecord student : students) {
			System.out.printf("%-22s %-10s %-10s", student.getFullName(), student.getId(),
					student.getBirthDate().format(DATE_FORMAT));
			for (int subject = 0; subject < StudentRecord.SUBJECTS.length; subject++) {
				System.out.printf(" %4d", student.getScore(subject));
			}
			System.out.printf(" %5.1f %5d%n", student.getAverage(), student.getRank());
		}
	}

	private String pick(String[] values) {
		return values[random.nextInt(values.length)];
	}
}
