package com.vti.backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.vti.utils.JdbcUtils;

// Exercise 4: Transaction
public class Exercise4 {
	private final JdbcUtils jdbcUtils;

	public Exercise4(JdbcUtils jdbcUtils) {
		this.jdbcUtils = jdbcUtils;
	}

	// B1: xóa tất cả nhân viên thuộc phòng ban, B2: xóa phòng ban. B1 (hoặc B2) lỗi thì rollback
	public void deleteDepartmentWithAccounts(int departmentId) throws Exception {
		Connection connection = jdbcUtils.connect();
		boolean oldAutoCommit = connection.getAutoCommit();
		connection.setAutoCommit(false);
		try (PreparedStatement deleteAccounts = connection
				.prepareStatement("DELETE FROM `account` WHERE department_id = ?");
				PreparedStatement deleteDepartment = connection
						.prepareStatement("DELETE FROM department WHERE department_id = ?")) {
			deleteAccounts.setInt(1, departmentId);
			int deletedAccounts = deleteAccounts.executeUpdate();
			deleteDepartment.setInt(1, departmentId);
			int deletedDepartments = deleteDepartment.executeUpdate();
			connection.commit();
			System.out.println("Commit: đã xóa " + deletedAccounts + " account và " + deletedDepartments
					+ " department.");
		} catch (SQLException e) {
			connection.rollback();
			throw new Exception("Rollback vì lỗi: " + e.getMessage(), e);
		} finally {
			connection.setAutoCommit(oldAutoCommit);
		}
	}
}
