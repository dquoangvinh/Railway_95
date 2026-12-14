package com.vti.backend.datalayer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Account;
import com.vti.entity.Department;
import com.vti.entity.Position;
import com.vti.utils.JdbcUtils;

public class AccountRepository extends BaseRepository implements IAccountRepository {
	private static final String SELECT_ACCOUNT = "SELECT a.account_id, a.email, a.username, a.full_name, "
			+ "a.create_date, d.department_id, d.department_name, p.position_id, p.position_name "
			+ "FROM `account` a LEFT JOIN department d ON a.department_id = d.department_id "
			+ "LEFT JOIN `position` p ON a.position_id = p.position_id ";

	public AccountRepository(JdbcUtils jdbcUtils) {
		super(jdbcUtils);
	}

	// Exercise 1 - Question 3a
	@Override
	public List<Account> getListAccounts() throws Exception {
		List<Account> accounts = new ArrayList<>();
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(SELECT_ACCOUNT + "ORDER BY a.account_id");
					ResultSet resultSet = statement.executeQuery()) {
				while (resultSet.next()) {
					accounts.add(toAccount(resultSet));
				}
			}
		} catch (SQLException e) {
			throw toException(e);
		}
		return accounts;
	}

	@Override
	public Account getAccountByID(int id) throws Exception {
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(SELECT_ACCOUNT + "WHERE a.account_id = ?")) {
				statement.setInt(1, id);
				try (ResultSet resultSet = statement.executeQuery()) {
					return resultSet.next() ? toAccount(resultSet) : null;
				}
			}
		} catch (SQLException e) {
			throw toException(e);
		}
	}

	@Override
	public boolean isAccountExists(String username) throws Exception {
		return exists("SELECT 1 FROM `account` WHERE username = ?", username);
	}

	@Override
	public boolean isAccountExists(int id) throws Exception {
		return exists("SELECT 1 FROM `account` WHERE account_id = ?", id);
	}

	@Override
	public boolean isEmailExists(String email) throws Exception {
		return exists("SELECT 1 FROM `account` WHERE email = ?", email);
	}

	@Override
	public boolean isDepartmentExists(int departmentId) throws Exception {
		return exists("SELECT 1 FROM department WHERE department_id = ?", departmentId);
	}

	@Override
	public boolean isPositionExists(int positionId) throws Exception {
		return exists("SELECT 1 FROM `position` WHERE position_id = ?", positionId);
	}

	@Override
	public void createAccount(String email, String username, String fullName, int departmentId, int positionId)
			throws Exception {
		executeUpdate("INSERT INTO `account` (email, username, full_name, department_id, position_id, create_date) "
				+ "VALUES (?, ?, ?, ?, ?, NOW())", email, username, fullName, departmentId, positionId);
	}

	@Override
	public void updateAccountByID(int id, String fullName, int departmentId, int positionId) throws Exception {
		executeUpdate("UPDATE `account` SET full_name = ?, department_id = ?, position_id = ? WHERE account_id = ?",
				fullName, departmentId, positionId, id);
	}

	@Override
	public void deleteAccount(int id) throws Exception {
		executeUpdate("DELETE FROM `account` WHERE account_id = ?", id);
	}

	static Account toAccount(ResultSet resultSet) throws SQLException {
		int departmentId = resultSet.getInt("department_id");
		Department department = resultSet.wasNull() ? null
				: new Department(departmentId, resultSet.getString("department_name"));
		int positionId = resultSet.getInt("position_id");
		Position position = resultSet.wasNull() ? null
				: new Position(positionId, resultSet.getString("position_name"));
		Timestamp createDate = resultSet.getTimestamp("create_date");
		return new Account(resultSet.getInt("account_id"), resultSet.getString("email"),
				resultSet.getString("username"), resultSet.getString("full_name"), department, position,
				createDate == null ? null : createDate.toLocalDateTime());
	}
}
