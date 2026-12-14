package com.vti.backend;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Department;
import com.vti.utils.JdbcUtils;

// Exercise 2: CRUD table department, Exercise 3: call procedure
public class DepartmentDao {
	private static final String NOT_FOUND = "Cannot find department which has id = ";
	private static final String NAME_EXISTS = "Department Name is Exists!";

	private final JdbcUtils jdbcUtils;

	public DepartmentDao(JdbcUtils jdbcUtils) {
		this.jdbcUtils = jdbcUtils;
	}

	// Question 1
	public List<Department> getDepartments() throws Exception {
		Connection connection = jdbcUtils.connect();
		String sql = "SELECT department_id, department_name FROM department ORDER BY department_id";
		List<Department> departments = new ArrayList<>();
		try (Statement statement = connection.createStatement(); ResultSet resultSet = statement.executeQuery(sql)) {
			while (resultSet.next()) {
				departments.add(new Department(resultSet.getInt(1), resultSet.getString(2)));
			}
		}
		return departments;
	}

	// Question 2 + 3
	public Department getDepartmentById(int id) throws Exception {
		Connection connection = jdbcUtils.connect();
		String sql = "SELECT department_id, department_name FROM department WHERE department_id = ?";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					return new Department(resultSet.getInt(1), resultSet.getString(2));
				}
			}
		}
		throw new Exception(NOT_FOUND + id);
	}

	// Question 4
	public boolean isDepartmentNameExists(String name) throws Exception {
		Connection connection = jdbcUtils.connect();
		String sql = "SELECT 1 FROM department WHERE department_name = ?";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, name);
			try (ResultSet resultSet = statement.executeQuery()) {
				return resultSet.next();
			}
		}
	}

	// Question 6 (method check id)
	public boolean isDepartmentIdExists(int id) throws Exception {
		Connection connection = jdbcUtils.connect();
		String sql = "SELECT 1 FROM department WHERE department_id = ?";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			try (ResultSet resultSet = statement.executeQuery()) {
				return resultSet.next();
			}
		}
	}

	// Question 5
	public void createDepartment(String name) throws Exception {
		if (isDepartmentNameExists(name)) {
			throw new Exception(NAME_EXISTS);
		}
		Connection connection = jdbcUtils.connect();
		String sql = "INSERT INTO department (department_name) VALUES (?)";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, name);
			statement.executeUpdate();
		}
	}

	// Question 6
	public void updateDepartmentName(int id, String newName) throws Exception {
		if (!isDepartmentIdExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		if (isDepartmentNameExists(newName)) {
			throw new Exception(NAME_EXISTS);
		}
		Connection connection = jdbcUtils.connect();
		String sql = "UPDATE department SET department_name = ? WHERE department_id = ?";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, newName);
			statement.setInt(2, id);
			statement.executeUpdate();
		}
	}

	// Question 7
	public void deleteDepartment(int id) throws Exception {
		if (!isDepartmentIdExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		Connection connection = jdbcUtils.connect();
		String sql = "DELETE FROM department WHERE department_id = ?";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		}
	}

	// Exercise 3 - Question 1: xóa bằng store procedure sp_delete_department (sql/sp_delete_department.sql)
	public void deleteDepartmentUsingProcedure(int id) throws Exception {
		if (!isDepartmentIdExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		Connection connection = jdbcUtils.connect();
		try (CallableStatement statement = connection.prepareCall("{CALL sp_delete_department(?)}")) {
			statement.setInt(1, id);
			statement.execute();
		}
	}
}
