package com.vti.backend.datalayer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.utils.JdbcUtils;

/** Truy vấn table `user` bằng JDBC. */
public class UserRepository implements IUserRepository {
	private final JdbcUtils jdbcUtils;

	public UserRepository(JdbcUtils jdbcUtils) {
		this.jdbcUtils = jdbcUtils;
	}

	@Override
	public List<Employee> getEmployeesByProjectId(int projectId) throws Exception {
		String sql = "SELECT id, full_name, email, project_id, pro_skill FROM `user` "
				+ "WHERE `role` = 'EMPLOYEE' AND project_id = ? ORDER BY id";
		List<Employee> employees = new ArrayList<>();
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(sql)) {
				statement.setInt(1, projectId);
				try (ResultSet resultSet = statement.executeQuery()) {
					while (resultSet.next()) {
						employees.add(new Employee(resultSet.getInt("id"), resultSet.getString("full_name"),
								resultSet.getString("email"), resultSet.getInt("project_id"),
								resultSet.getString("pro_skill")));
					}
				}
			}
		} catch (SQLException e) {
			throw new Exception("Lỗi khi lấy employee của project " + projectId + ": " + e.getMessage(), e);
		}
		return employees;
	}

	@Override
	public List<Manager> getManagers() throws Exception {
		String sql = "SELECT id, full_name, email, project_id, exp_in_year FROM `user` "
				+ "WHERE `role` = 'MANAGER' ORDER BY project_id, id";
		List<Manager> managers = new ArrayList<>();
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(sql);
					ResultSet resultSet = statement.executeQuery()) {
				while (resultSet.next()) {
					managers.add(toManager(resultSet));
				}
			}
		} catch (SQLException e) {
			throw new Exception("Lỗi khi lấy danh sách manager: " + e.getMessage(), e);
		}
		return managers;
	}

	@Override
	public Manager findManagerByEmailAndPassword(String email, String passwordHash) throws Exception {
		// Dùng PreparedStatement để tránh SQL injection
		String sql = "SELECT id, full_name, email, project_id, exp_in_year FROM `user` "
				+ "WHERE `role` = 'MANAGER' AND email = ? AND `password` = ?";
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(sql)) {
				statement.setString(1, email);
				statement.setString(2, passwordHash);
				try (ResultSet resultSet = statement.executeQuery()) {
					return resultSet.next() ? toManager(resultSet) : null;
				}
			}
		} catch (SQLException e) {
			throw new Exception("Lỗi khi đăng nhập: " + e.getMessage(), e);
		}
	}

	private static Manager toManager(ResultSet resultSet) throws SQLException {
		return new Manager(resultSet.getInt("id"), resultSet.getString("full_name"), resultSet.getString("email"),
				resultSet.getInt("project_id"), resultSet.getInt("exp_in_year"));
	}
}
