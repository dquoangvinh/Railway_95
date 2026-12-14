package com.vti.backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Account;
import com.vti.entity.Department;
import com.vti.utils.JdbcUtils;

// Exercise 2 - Question 8: CRUD table account, get list và get by id có in tên department
public class AccountDao {
	private static final String NOT_FOUND = "Cannot find account which has id = ";
	private static final String SELECT_ACCOUNT = "SELECT a.account_id, a.email, a.username, a.full_name, "
			+ "a.position_id, a.create_date, d.department_id, d.department_name " + "FROM `account` a "
			+ "LEFT JOIN department d ON a.department_id = d.department_id ";

	private final JdbcUtils jdbcUtils;

	public AccountDao(JdbcUtils jdbcUtils) {
		this.jdbcUtils = jdbcUtils;
	}

	public List<Account> getAccounts() throws Exception {
		Connection connection = jdbcUtils.connect();
		List<Account> accounts = new ArrayList<>();
		try (PreparedStatement statement = connection.prepareStatement(SELECT_ACCOUNT + "ORDER BY a.account_id");
				ResultSet resultSet = statement.executeQuery()) {
			while (resultSet.next()) {
				accounts.add(toAccount(resultSet));
			}
		}
		return accounts;
	}

	public Account getAccountById(int id) throws Exception {
		Connection connection = jdbcUtils.connect();
		try (PreparedStatement statement = connection.prepareStatement(SELECT_ACCOUNT + "WHERE a.account_id = ?")) {
			statement.setInt(1, id);
			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					return toAccount(resultSet);
				}
			}
		}
		throw new Exception(NOT_FOUND + id);
	}

	public boolean isAccountIdExists(int id) throws Exception {
		return exists("SELECT 1 FROM `account` WHERE account_id = ?", id);
	}

	public boolean isUsernameExists(String username) throws Exception {
		return exists("SELECT 1 FROM `account` WHERE username = ?", username);
	}

	public boolean isEmailExists(String email) throws Exception {
		return exists("SELECT 1 FROM `account` WHERE email = ?", email);
	}

	public void createAccount(String email, String username, String fullName, int departmentId, int positionId)
			throws Exception {
		if (isEmailExists(email)) {
			throw new Exception("Email is Exists!");
		}
		if (isUsernameExists(username)) {
			throw new Exception("Username is Exists!");
		}
		Connection connection = jdbcUtils.connect();
		String sql = "INSERT INTO `account` (email, username, full_name, department_id, position_id, create_date) "
				+ "VALUES (?, ?, ?, ?, ?, NOW())";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, email);
			statement.setString(2, username);
			statement.setString(3, fullName);
			statement.setInt(4, departmentId);
			statement.setInt(5, positionId);
			statement.executeUpdate();
		}
	}

	public void updateAccount(int id, String fullName, int departmentId) throws Exception {
		if (!isAccountIdExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		Connection connection = jdbcUtils.connect();
		String sql = "UPDATE `account` SET full_name = ?, department_id = ? WHERE account_id = ?";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, fullName);
			statement.setInt(2, departmentId);
			statement.setInt(3, id);
			statement.executeUpdate();
		}
	}

	public void deleteAccount(int id) throws Exception {
		if (!isAccountIdExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		Connection connection = jdbcUtils.connect();
		try (PreparedStatement statement = connection.prepareStatement("DELETE FROM `account` WHERE account_id = ?")) {
			statement.setInt(1, id);
			statement.executeUpdate();
		}
	}

	private boolean exists(String sql, Object value) throws Exception {
		Connection connection = jdbcUtils.connect();
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setObject(1, value);
			try (ResultSet resultSet = statement.executeQuery()) {
				return resultSet.next();
			}
		}
	}

	private static Account toAccount(ResultSet resultSet) throws Exception {
		int departmentId = resultSet.getInt("department_id");
		Department department = resultSet.wasNull() ? null
				: new Department(departmentId, resultSet.getString("department_name"));
		Timestamp createDate = resultSet.getTimestamp("create_date");
		return new Account(resultSet.getInt("account_id"), resultSet.getString("email"),
				resultSet.getString("username"), resultSet.getString("full_name"), department,
				resultSet.getInt("position_id"), createDate == null ? null : createDate.toLocalDateTime());
	}
}
