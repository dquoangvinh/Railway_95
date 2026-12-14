package com.vti.backend.presentationlayer;

import java.util.List;

import com.vti.backend.businesslayer.IAccountService;
import com.vti.entity.Account;

// Exercise 3 - Question 1: validation ở controller
public class AccountController {
	private static final String EMAIL_REGEX = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$";
	private static final int MAX_EMAIL_LENGTH = 100;
	private static final int MAX_USERNAME_LENGTH = 50;
	private static final int MAX_FULL_NAME_LENGTH = 100;

	private final IAccountService service;

	public AccountController(IAccountService service) {
		this.service = service;
	}

	// Exercise 1 - Question 3c
	public List<Account> getListAccounts() throws Exception {
		return service.getListAccounts();
	}

	public Account getAccountByID(int id) throws Exception {
		validateId(id);
		return service.getAccountByID(id);
	}

	public boolean isAccountExists(String username) throws Exception {
		validateText(username, "Username", MAX_USERNAME_LENGTH);
		return service.isAccountExists(username);
	}

	public boolean isAccountExists(int id) throws Exception {
		validateId(id);
		return service.isAccountExists(id);
	}

	public void createAccount(String email, String username, String fullName, int departmentId, int positionId)
			throws Exception {
		validateText(email, "Email", MAX_EMAIL_LENGTH);
		if (!email.matches(EMAIL_REGEX)) {
			throw new IllegalArgumentException("Email không đúng định dạng!");
		}
		validateText(username, "Username", MAX_USERNAME_LENGTH);
		if (username.contains(" ")) {
			throw new IllegalArgumentException("Username không được chứa dấu cách!");
		}
		validateText(fullName, "Full name", MAX_FULL_NAME_LENGTH);
		validateId(departmentId);
		validateId(positionId);
		service.createAccount(email, username, fullName, departmentId, positionId);
	}

	public void updateAccountByID(int id, String fullName, int departmentId, int positionId) throws Exception {
		validateId(id);
		validateText(fullName, "Full name", MAX_FULL_NAME_LENGTH);
		validateId(departmentId);
		validateId(positionId);
		service.updateAccountByID(id, fullName, departmentId, positionId);
	}

	public void deleteAccount(int id) throws Exception {
		validateId(id);
		service.deleteAccount(id);
	}

	static void validateId(int id) {
		if (id <= 0) {
			throw new IllegalArgumentException("Id phải > 0!");
		}
	}

	static void validateText(String value, String field, int maxLength) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(field + " không được để trống!");
		}
		if (value.length() > maxLength) {
			throw new IllegalArgumentException(field + " không được dài quá " + maxLength + " ký tự!");
		}
	}
}
