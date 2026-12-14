package com.vti.backend.presentationlayer;

import java.util.List;

import com.vti.backend.businesslayer.IUserService;
import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.utils.Validator;

/** Nhận yêu cầu từ frontend và kiểm tra dữ liệu đầu vào. */
public class UserController {
	private final IUserService service;

	public UserController(IUserService service) {
		this.service = service;
	}

	/** Question 2 */
	public List<Employee> getEmployeesByProjectId(int projectId) throws Exception {
		if (projectId <= 0) {
			throw new IllegalArgumentException("Project id phải > 0!");
		}
		return service.getEmployeesByProjectId(projectId);
	}

	/** Question 3 */
	public List<Manager> getManagers() throws Exception {
		return service.getManagers();
	}

	/** Question 4: kiểm tra định dạng email, độ dài password trước khi login. */
	public Manager loginManager(String email, String password) throws Exception {
		if (!Validator.isValidEmail(email)) {
			throw new IllegalArgumentException("Email không đúng định dạng!");
		}
		if (!Validator.isValidPassword(password)) {
			throw new IllegalArgumentException("Password phải từ " + Validator.PASSWORD_MIN_LENGTH + " tới "
					+ Validator.PASSWORD_MAX_LENGTH + " ký tự!");
		}
		return service.loginManager(email, password);
	}
}
