package com.vti.backend.businesslayer;

import java.util.List;

import com.vti.entity.Account;

public interface IAccountService {
	List<Account> getListAccounts() throws Exception;

	Account getAccountByID(int id) throws Exception;

	boolean isAccountExists(String username) throws Exception;

	boolean isAccountExists(int id) throws Exception;

	void createAccount(String email, String username, String fullName, int departmentId, int positionId)
			throws Exception;

	void updateAccountByID(int id, String fullName, int departmentId, int positionId) throws Exception;

	void deleteAccount(int id) throws Exception;
}
