package com.vti.frontend;

import java.util.List;

import com.vti.backend.presentationlayer.UserController;
import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.utils.ScannerUtils;

/** Các chức năng hiển thị trên console. */
public class Function {
	private static final String EMPLOYEE_LINE = "+-----+--------------------------+-------------------------------+------------+-----------+";
	private static final String EMPLOYEE_FORMAT = "| %-3s | %-24s | %-29s | %-10s | %-9s |%n";
	private static final String MANAGER_LINE = "+------------+-----+--------------------------+-------------------------------+-------------+";
	private static final String MANAGER_FORMAT = "| %-10s | %-3s | %-24s | %-29s | %-11s |%n";

	private final UserController controller;

	public Function(UserController controller) {
		this.controller = controller;
	}

	/** Question 4: login tới khi đúng tài khoản manager. */
	public Manager login() {
		while (true) {
			System.out.println("========== LOGIN MANAGER ==========");
			String email = ScannerUtils.inputEmail("Email: ");
			String password = ScannerUtils.inputPassword("Password: ");
			try {
				Manager manager = controller.loginManager(email, password);
				System.out.println("Đăng nhập thành công! Xin chào " + manager.getFullName());
				return manager;
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}

	/** Question 2 */
	public void showEmployeesByProject() throws Exception {
		int projectId = ScannerUtils.inputPositiveInt("Nhập id project: ");
		List<Employee> employees = controller.getEmployeesByProjectId(projectId);
		if (employees.isEmpty()) {
			System.out.println("Project " + projectId + " không có employee nào.");
			return;
		}
		System.out.println(EMPLOYEE_LINE);
		System.out.printf(EMPLOYEE_FORMAT, "ID", "Full name", "Email", "Project ID", "Pro skill");
		System.out.println(EMPLOYEE_LINE);
		for (Employee employee : employees) {
			System.out.printf(EMPLOYEE_FORMAT, employee.getId(), employee.getFullName(), employee.getEmail(),
					employee.getProjectId(), employee.getProSkill());
		}
		System.out.println(EMPLOYEE_LINE);
	}

	/** Question 3 */
	public void showManagers() throws Exception {
		List<Manager> managers = controller.getManagers();
		System.out.println(MANAGER_LINE);
		System.out.printf(MANAGER_FORMAT, "Project ID", "ID", "Full name", "Email", "Exp in year");
		System.out.println(MANAGER_LINE);
		for (Manager manager : managers) {
			System.out.printf(MANAGER_FORMAT, manager.getProjectId(), manager.getId(), manager.getFullName(),
					manager.getEmail(), manager.getExpInYear());
		}
		System.out.println(MANAGER_LINE);
	}
}
