package com.vti.backend;

import com.vti.entity.exercise1.Classroom;
import com.vti.entity.exercise1.Club;
import com.vti.entity.exercise1.CreditClass;
import com.vti.entity.exercise1.Stationery;
import com.vti.entity.exercise1.Student;
import com.vti.entity.exercise1.StudentLevel;
import com.vti.entity.exercise1.Subject;
import com.vti.entity.exercise1.Teacher;
import com.vti.entity.exercise1.Tuition;

// Exercise 1: demo hệ thống quản lý sinh viên theo hướng đối tượng
public class Exercise1 {
	public void demo() {
		Teacher teacherJava = new Teacher("GV01", "Nguyễn Văn Huấn", 35, "Hà Nội", "0901000001", 20_000_000, "ThS");
		Teacher teacherSql = new Teacher("GV02", "Trần Thị Lan", 40, "Nam Định", "0901000002", 22_000_000, "TS");
		Subject java = new Subject("JAVA", "Lập trình Java", 3);
		Subject sql = new Subject("SQL", "Cơ sở dữ liệu", 3);
		Classroom room1 = new Classroom("P101", 20, 40);
		Classroom room2 = new Classroom("P102", 1, 2); // phòng nhỏ chỉ có 2 chỗ
		CreditClass javaClass = new CreditClass("JAVA-01", java, "Thứ 2, 7h - 9h", room1, 50, teacherJava);
		CreditClass sqlClass = new CreditClass("SQL-01", sql, "Thứ 4, 13h - 15h", room2, 30, teacherSql);

		Student vinh = new Student("SV01", "Dương Quang Vinh", 22, "Thường Tín", "0911000001", StudentLevel.DAI_HOC, 2021);
		Student an = new Student("SV02", "Lê Văn An", 20, "Hà Đông", "0911000002", StudentLevel.CAO_DANG, 2023);
		Student binh = new Student("SV03", "Phạm Thị Bình", 21, "Nam Định", "0911000003", StudentLevel.DAI_HOC, 2022);

		vinh.introduce();
		an.introduce();
		teacherJava.introduce();

		vinh.registerClass(javaClass);
		vinh.registerClass(sqlClass);
		vinh.registerClass(sqlClass); // đăng ký trùng
		an.registerClass(sqlClass);
		binh.registerClass(sqlClass); // lớp đã đủ chỗ
		an.registerClass(javaClass);
		System.out.println(javaClass);
		System.out.println(sqlClass);

		teacherJava.teach(javaClass);
		vinh.study();
		vinh.doHomework(java);
		teacherJava.grade(javaClass, vinh, 8.5);
		teacherSql.grade(sqlClass, vinh, 3.5);
		System.out.println(vinh.getName() + " tích lũy " + vinh.getAccumulatedCredits() + "/"
				+ vinh.getLevel().getRequiredCredits() + " tín chỉ, đủ điều kiện tốt nghiệp: " + vinh.canGraduate());

		System.out.println("Học phí " + vinh.getName() + ": " + Tuition.calculate(vinh));
		vinh.payTuition(1_000_000);
		System.out.println("Còn nợ: " + Tuition.debt(vinh));
		System.out.println("Học phí " + an.getName() + " (cao đẳng): " + Tuition.calculate(an));

		Club club = new Club("IT", teacherJava);
		club.join(vinh);
		club.join(an);
		System.out.println(club);

		Stationery markers = new Stationery("bút dạ", 10);
		markers.handOut(javaClass, 4);
		markers.handOut(sqlClass, 8);
	}
}
