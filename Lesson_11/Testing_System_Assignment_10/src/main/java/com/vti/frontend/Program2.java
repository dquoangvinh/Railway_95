package com.vti.frontend;

import com.vti.backend.AccountDao;
import com.vti.backend.DepartmentDao;
import com.vti.utils.JdbcUtils;
import com.vti.utils.ScannerUtils;

// Exercise 2: CRUD Department (Q1–Q7) và Account (Q8), Exercise 3: call procedure
public class Program2 {
	public static void main(String[] args) throws Exception {
		JdbcUtils jdbcUtils = new JdbcUtils();
		DepartmentDao departmentDao = new DepartmentDao(jdbcUtils);
		AccountDao accountDao = new AccountDao(jdbcUtils);
		try {
			while (true) {
				System.out.println("\n=== DEPARTMENT ===  1. Danh sách  2. Department id = 5  3. Tìm theo id  "
						+ "4. Check tên tồn tại  5. Tạo  6. Đổi tên  7. Xóa  8. Xóa bằng procedure");
				System.out.println("=== ACCOUNT ===  9. Danh sách  10. Tìm theo id  11. Tạo  12. Sửa  13. Xóa  0. Thoát");
				int choose = ScannerUtils.inputInt("Mời chọn: ");
				if (choose == 0) {
					return;
				}
				try {
					handle(choose, departmentDao, accountDao);
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
		} finally {
			jdbcUtils.disconnect();
		}
	}

	private static void handle(int choose, DepartmentDao departmentDao, AccountDao accountDao) throws Exception {
		switch (choose) {
		case 1 -> departmentDao.getDepartments().forEach(System.out::println);
		case 2 -> System.out.println(departmentDao.getDepartmentById(5));
		case 3 -> System.out.println(departmentDao.getDepartmentById(ScannerUtils.inputInt("Nhập id: ")));
		case 4 -> {
			String name = ScannerUtils.inputString("Nhập tên: ");
			System.out.println("Tên " + name + " tồn tại: " + departmentDao.isDepartmentNameExists(name));
		}
		case 5 -> {
			departmentDao.createDepartment(ScannerUtils.inputString("Nhập tên department: "));
			System.out.println("Tạo department thành công!");
		}
		case 6 -> {
			int id = ScannerUtils.inputInt("Nhập id: ");
			departmentDao.updateDepartmentName(id, ScannerUtils.inputString("Nhập tên mới: "));
			System.out.println("Update department thành công!");
		}
		case 7 -> {
			departmentDao.deleteDepartment(ScannerUtils.inputInt("Nhập id muốn xóa: "));
			System.out.println("Xóa department thành công!");
		}
		case 8 -> {
			departmentDao.deleteDepartmentUsingProcedure(ScannerUtils.inputInt("Nhập id muốn xóa: "));
			System.out.println("Xóa department bằng procedure thành công!");
		}
		case 9 -> accountDao.getAccounts().forEach(System.out::println);
		case 10 -> System.out.println(accountDao.getAccountById(ScannerUtils.inputInt("Nhập id: ")));
		case 11 -> {
			String email = ScannerUtils.inputString("Email: ");
			String username = ScannerUtils.inputString("Username: ");
			String fullName = ScannerUtils.inputString("Full name: ");
			int departmentId = ScannerUtils.inputInt("Department id: ");
			int positionId = ScannerUtils.inputInt("Position id: ");
			accountDao.createAccount(email, username, fullName, departmentId, positionId);
			System.out.println("Tạo account thành công!");
		}
		case 12 -> {
			int id = ScannerUtils.inputInt("Nhập id account: ");
			String fullName = ScannerUtils.inputString("Full name mới: ");
			int departmentId = ScannerUtils.inputInt("Department id mới: ");
			accountDao.updateAccount(id, fullName, departmentId);
			System.out.println("Update account thành công!");
		}
		case 13 -> {
			accountDao.deleteAccount(ScannerUtils.inputInt("Nhập id muốn xóa: "));
			System.out.println("Xóa account thành công!");
		}
		default -> System.out.println("Chức năng không hợp lệ!");
		}
	}

}
