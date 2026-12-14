package com.vti.frontend;

import com.vti.backend.businesslayer.UserService;
import com.vti.backend.datalayer.UserRepository;
import com.vti.backend.presentationlayer.UserController;
import com.vti.utils.JdbcUtils;
import com.vti.utils.ScannerUtils;

/** Chạy chương trình: login manager trước, sau đó mở menu. */
public class Program {
	public static void main(String[] args) throws Exception {
		JdbcUtils jdbcUtils = new JdbcUtils();
		Function function = new Function(new UserController(new UserService(new UserRepository(jdbcUtils))));
		try {
			function.login();
			while (true) {
				System.out.println();
				System.out.println("1. Xem employee của 1 project");
				System.out.println("2. Xem manager của các project");
				System.out.println("3. Đăng xuất");
				System.out.println("0. Thoát");
				switch (ScannerUtils.inputString("Mời chọn: ")) {
				case "1" -> run(function::showEmployeesByProject);
				case "2" -> run(function::showManagers);
				case "3" -> {
					System.out.println("Đã đăng xuất.");
					function.login();
				}
				case "0" -> {
					System.out.println("Tạm biệt!");
					return;
				}
				default -> System.out.println("Chức năng không hợp lệ!");
				}
			}
		} finally {
			jdbcUtils.disconnect();
		}
	}

	@FunctionalInterface
	private interface Action {
		void run() throws Exception;
	}

	private static void run(Action action) {
		try {
			action.run();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
