package com.vti.frontend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Random;

import com.vti.backend.LoDeManager;
import com.vti.entity.lode.Bet;
import com.vti.entity.lode.BetType;
import com.vti.entity.lode.LoDeAccount;
import com.vti.entity.lode.LotteryResult;
import com.vti.entity.lode.Role;
import com.vti.utils.ScannerUtils;

// Exercise 5 - Question 3: menu chương trình lô đề
public class ProgramLoDe {
	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private static final String DATA_FOLDER = "data/lode";

	private final LoDeManager manager = new LoDeManager(DATA_FOLDER, new Random());

	public static void main(String[] args) {
		new ProgramLoDe().run();
	}

	private void run() {
		while (true) {
			LoDeAccount account = manager.getCurrentAccount();
			System.out.println();
			if (account == null) {
				System.out.println("=== LÔ ĐỀ ===  1. Đăng ký  2. Đăng nhập  3. Xem kết quả theo ngày  "
						+ "4. Lọc kết quả từ ngày - tới ngày  0. Thoát");
			} else {
				System.out.println("=== Xin chào " + account.getFullName() + " (" + account.getRole() + "), số dư: "
						+ account.getBalance() + " ===");
				System.out.println("3. Xem kết quả theo ngày  4. Lọc kết quả  5. Nạp tiền  6. Chơi đề  7. Chơi lô  "
						+ "8. Lịch sử chơi  9. Quay thưởng (admin)  10. Xem tất cả tài khoản (admin)  11. Đăng xuất  0. Thoát");
			}
			System.out.print("Mời chọn: ");
			int choose = ScannerUtils.inputInt("Phải nhập số, mời chọn lại: ");
			try {
				if (choose == 0) {
					System.out.println("Tạm biệt!");
					return;
				}
				handle(choose, account);
			} catch (Exception e) {
				System.out.println("Lỗi: " + e.getMessage());
			}
		}
	}

	private void handle(int choose, LoDeAccount account) throws Exception {
		if (account == null && choose != 1 && choose != 2 && choose != 3 && choose != 4) {
			System.out.println("Chức năng không hợp lệ!");
			return;
		}
		switch (choose) {
		case 1 -> register();
		case 2 -> {
			System.out.print("Username: ");
			String username = ScannerUtils.inputString();
			System.out.print("Password: ");
			String password = ScannerUtils.inputString();
			manager.login(username, password);
			System.out.println("Đăng nhập thành công!");
		}
		case 3 -> System.out.println(manager.getResultByDate(inputDate("Nhập ngày (dd/MM/yyyy): ")));
		case 4 -> {
			List<LotteryResult> results = manager.getResultsBetween(inputDate("Từ ngày (dd/MM/yyyy): "),
					inputDate("Tới ngày (dd/MM/yyyy): "));
			if (results.isEmpty()) {
				System.out.println("Không có kết quả nào trong khoảng này.");
			}
			for (LotteryResult result : results) {
				System.out.println(result);
				System.out.println("  => Đề: " + result.getDe());
			}
		}
		case 5 -> {
			System.out.print("Số tiền muốn nạp: ");
			System.out.println("Số dư mới: " + manager.deposit(inputAmount()));
		}
		case 6, 7 -> {
			BetType type = choose == 6 ? BetType.DE : BetType.LO;
			System.out.print("Số muốn chơi (2 chữ số): ");
			String number = ScannerUtils.inputString();
			System.out.print("Tiền cược: ");
			long amount = inputAmount();
			LocalDate date = inputDate("Chơi cho ngày (dd/MM/yyyy): ");
			manager.placeBet(type, number, amount, date);
			System.out.println("Đã ghi nhận lượt chơi " + type + " số " + number + ".");
		}
		case 8 -> {
			for (Bet bet : manager.getMyBets()) {
				System.out.println(bet);
			}
		}
		case 9 -> {
			if (account.getRole() != Role.ADMIN) {
				System.out.println("Chỉ admin mới dùng được chức năng này!");
				return;
			}
			LotteryResult result = manager.draw(inputDate("Quay thưởng cho ngày (dd/MM/yyyy): "));
			System.out.println(result);
			System.out.println("  => Đề: " + result.getDe());
		}
		case 10 -> printAccounts(manager.getAllAccounts());
		case 11 -> {
			manager.logout();
			System.out.println("Đã đăng xuất.");
		}
		default -> System.out.println("Chức năng không hợp lệ!");
		}
	}

	private void register() throws Exception {
		System.out.print("Username: ");
		String username = ScannerUtils.inputString();
		System.out.print("Password: ");
		String password = ScannerUtils.inputString();
		System.out.print("Họ tên: ");
		String fullName = ScannerUtils.inputString();
		System.out.print("Loại tài khoản (1: ADMIN, 2: USER): ");
		int roleChoose = ScannerUtils.inputInt("Phải nhập 1 hoặc 2: ");
		Role role = roleChoose == 1 ? Role.ADMIN : Role.USER;
		manager.register(username, password, fullName, role);
		System.out.println("Đăng ký thành công tài khoản " + role + "!");
	}

	// Giống SELECT * FROM Account nhưng ẩn mật khẩu
	private static void printAccounts(List<LoDeAccount> accounts) {
		String line = "+----------------+----------------------+-------+--------------+----------+";
		System.out.println(line);
		System.out.printf("| %-14s | %-20s | %-5s | %12s | %-8s |%n", "username", "full_name", "role", "balance",
				"password");
		System.out.println(line);
		for (LoDeAccount account : accounts) {
			System.out.printf("| %-14s | %-20s | %-5s | %12d | %-8s |%n", account.getUsername(),
					account.getFullName(), account.getRole(), account.getBalance(), "******");
		}
		System.out.println(line);
	}

	private static LocalDate inputDate(String message) {
		while (true) {
			System.out.print(message);
			try {
				return LocalDate.parse(ScannerUtils.inputString(), DATE_FORMAT);
			} catch (DateTimeParseException e) {
				System.out.println("Sai định dạng ngày, mời nhập lại.");
			}
		}
	}

	private static long inputAmount() {
		while (true) {
			try {
				return Long.parseLong(ScannerUtils.inputString());
			} catch (NumberFormatException e) {
				System.out.print("Số tiền phải là số nguyên, mời nhập lại: ");
			}
		}
	}
}
