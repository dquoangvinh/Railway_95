package com.vti.backend.businesslayer;

import java.util.List;

import com.vti.backend.datalayer.IAccountRepository;
import com.vti.entity.Account;

// Exercise 3 - Question 2: handling business logic ở service
public class AccountService implements IAccountService {
	private static final String NOT_FOUND = "Cannot find account which has id = ";

	private final IAccountRepository repository;

	public AccountService(IAccountRepository repository) {
		this.repository = repository;
	}

	// Exercise 1 - Question 3b
	@Override
	public List<Account> getListAccounts() throws Exception {
		return repository.getListAccounts();
	}

	@Override
	public Account getAccountByID(int id) throws Exception {
		Account account = repository.getAccountByID(id);
		if (account == null) {
			throw new Exception(NOT_FOUND + id);
		}
		return account;
	}

	@Override
	public boolean isAccountExists(String username) throws Exception {
		return repository.isAccountExists(username);
	}

	@Override
	public boolean isAccountExists(int id) throws Exception {
		return repository.isAccountExists(id);
	}

	@Override
	public void createAccount(String email, String username, String fullName, int departmentId, int positionId)
			throws Exception {
		if (repository.isEmailExists(email)) {
			throw new Exception("Email " + email + " đã tồn tại!");
		}
		if (repository.isAccountExists(username)) {
			throw new Exception("Username " + username + " đã tồn tại!");
		}
		checkDepartmentAndPosition(departmentId, positionId);
		repository.createAccount(email, username, fullName, departmentId, positionId);
	}

	@Override
	public void updateAccountByID(int id, String fullName, int departmentId, int positionId) throws Exception {
		if (!repository.isAccountExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		checkDepartmentAndPosition(departmentId, positionId);
		repository.updateAccountByID(id, fullName, departmentId, positionId);
	}

	@Override
	public void deleteAccount(int id) throws Exception {
		if (!repository.isAccountExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		repository.deleteAccount(id);
	}

	private void checkDepartmentAndPosition(int departmentId, int positionId) throws Exception {
		if (!repository.isDepartmentExists(departmentId)) {
			throw new Exception("Cannot find department which has id = " + departmentId);
		}
		if (!repository.isPositionExists(positionId)) {
			throw new Exception("Cannot find position which has id = " + positionId);
		}
	}
}
