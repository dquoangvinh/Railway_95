package com.vti.frontend;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.vti.backend.presentationlayer.AccountController;
import com.vti.backend.presentationlayer.GroupController;
import com.vti.entity.Account;
import com.vti.entity.Group;
import com.vti.utils.ScannerUtils;

// Exercise 4: menu ở frontend để demo các chức năng
public class Menu {
	private static final String ACCOUNT_LINE = "+-----+---------------------------+-----------------+---------------------------+-----------------+--------------+";
	private static final String ACCOUNT_FORMAT = "| %-3s | %-25s | %-15s | %-25s | %-15s | %-12s |%n";
	private static final String GROUP_LINE = "+-----+---------------------------+---------------------------+---------------------+";
	private static final String GROUP_FORMAT = "| %-3s | %-25s | %-25s | %-19s |%n";

	private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	private final AccountController accountController;
	private final GroupController groupController;

	public Menu(AccountController accountController, GroupController groupController) {
		this.accountController = accountController;
		this.groupController = groupController;
	}

	public void show() {
		while (true) {
			System.out.println();
			System.out.println("========== ACCOUNT ==========      ========== GROUP ==========");
			System.out.println("1. Danh sách account               8. Danh sách group");
			System.out.println("2. Tìm account theo id             9. Tìm group theo id");
			System.out.println("3. Check username tồn tại         10. Check tên group tồn tại");
			System.out.println("4. Check account id tồn tại       11. Tạo group");
			System.out.println("5. Tạo account                    12. Đổi tên group");
			System.out.println("6. Sửa account                    13. Xóa group");
			System.out.println("7. Xóa account                     0. Thoát");
			int choose = ScannerUtils.inputInt("Mời chọn: ");
			if (choose == 0) {
				System.out.println("Tạm biệt!");
				return;
			}
			try {
				handle(choose);
			} catch (Exception e) {
				// Lỗi validation (controller), business (service) và database (repository) đều được in ra ở đây
				System.out.println("Lỗi: " + e.getMessage());
			}
		}
	}

	private void handle(int choose) throws Exception {
		switch (choose) {
		case 1 -> printAccounts(accountController.getListAccounts());
		case 2 -> printAccounts(List.of(accountController.getAccountByID(ScannerUtils.inputInt("Nhập id: "))));
		case 3 -> {
			String username = ScannerUtils.inputString("Nhập username: ");
			System.out.println("Username tồn tại: " + accountController.isAccountExists(username));
		}
		case 4 -> {
			int id = ScannerUtils.inputInt("Nhập id: ");
			System.out.println("Account id tồn tại: " + accountController.isAccountExists(id));
		}
		case 5 -> {
			String email = ScannerUtils.inputString("Email: ");
			String username = ScannerUtils.inputString("Username: ");
			String fullName = ScannerUtils.inputString("Full name: ");
			int departmentId = ScannerUtils.inputInt("Department id: ");
			int positionId = ScannerUtils.inputInt("Position id: ");
			accountController.createAccount(email, username, fullName, departmentId, positionId);
			System.out.println("Tạo account thành công!");
		}
		case 6 -> {
			int id = ScannerUtils.inputInt("Id account muốn sửa: ");
			String fullName = ScannerUtils.inputString("Full name mới: ");
			int departmentId = ScannerUtils.inputInt("Department id mới: ");
			int positionId = ScannerUtils.inputInt("Position id mới: ");
			accountController.updateAccountByID(id, fullName, departmentId, positionId);
			System.out.println("Sửa account thành công!");
		}
		case 7 -> {
			accountController.deleteAccount(ScannerUtils.inputInt("Id account muốn xóa: "));
			System.out.println("Xóa account thành công!");
		}
		case 8 -> printGroups(groupController.getListGroups());
		case 9 -> printGroups(List.of(groupController.getGroupByID(ScannerUtils.inputInt("Nhập id: "))));
		case 10 -> {
			String name = ScannerUtils.inputString("Nhập tên group: ");
			System.out.println("Tên group tồn tại: " + groupController.isGroupExists(name));
		}
		case 11 -> {
			String name = ScannerUtils.inputString("Tên group: ");
			int creatorId = ScannerUtils.inputInt("Id account tạo group: ");
			groupController.createGroup(name, creatorId);
			System.out.println("Tạo group thành công!");
		}
		case 12 -> {
			int id = ScannerUtils.inputInt("Id group muốn đổi tên: ");
			groupController.updateGroupByID(id, ScannerUtils.inputString("Tên mới: "));
			System.out.println("Đổi tên group thành công!");
		}
		case 13 -> {
			groupController.deleteGroup(ScannerUtils.inputInt("Id group muốn xóa: "));
			System.out.println("Xóa group thành công!");
		}
		default -> System.out.println("Chức năng không hợp lệ!");
		}
	}

	private static void printAccounts(List<Account> accounts) {
		System.out.println(ACCOUNT_LINE);
		System.out.printf(ACCOUNT_FORMAT, "ID", "Email", "Username", "Full name", "Department", "Position");
		System.out.println(ACCOUNT_LINE);
		for (Account account : accounts) {
			System.out.printf(ACCOUNT_FORMAT, account.getId(), account.getEmail(), account.getUsername(),
					account.getFullName(), account.getDepartment(), account.getPosition());
		}
		System.out.println(ACCOUNT_LINE);
	}

	private static void printGroups(List<Group> groups) {
		System.out.println(GROUP_LINE);
		System.out.printf(GROUP_FORMAT, "ID", "Group name", "Creator", "Create date");
		System.out.println(GROUP_LINE);
		for (Group group : groups) {
			System.out.printf(GROUP_FORMAT, group.getId(), group.getName(),
					group.getCreator() == null ? "" : group.getCreator().getFullName(),
					group.getCreateDate() == null ? "" : group.getCreateDate().format(DATE_TIME_FORMAT));
		}
		System.out.println(GROUP_LINE);
	}
}
