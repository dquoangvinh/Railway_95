package com.vti.backend.datalayer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import com.vti.utils.JdbcUtils;

// Exercise 3 - Question 1: xử lý exception ở repository, đổi lỗi SQL thành message dễ hiểu
public abstract class BaseRepository {
	protected final JdbcUtils jdbcUtils;

	protected BaseRepository(JdbcUtils jdbcUtils) {
		this.jdbcUtils = jdbcUtils;
	}

	protected boolean exists(String sql, Object value) throws Exception {
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(sql)) {
				statement.setObject(1, value);
				try (ResultSet resultSet = statement.executeQuery()) {
					return resultSet.next();
				}
			}
		} catch (SQLException e) {
			throw toException(e);
		}
	}

	protected int executeUpdate(String sql, Object... params) throws Exception {
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(sql)) {
				for (int i = 0; i < params.length; i++) {
					statement.setObject(i + 1, params[i]);
				}
				return statement.executeUpdate();
			}
		} catch (SQLException e) {
			throw toException(e);
		}
	}

	protected static Exception toException(SQLException e) {
		if (e instanceof SQLIntegrityConstraintViolationException) {
			return new Exception("Dữ liệu đang được dùng ở bảng khác hoặc bị trùng, không thể thực hiện! ("
					+ e.getMessage() + ")", e);
		}
		return new Exception("Lỗi database: " + e.getMessage(), e);
	}
}
