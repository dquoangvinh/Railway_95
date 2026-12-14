package com.vti.backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Position;
import com.vti.utils.JdbcUtils;

// Exercise 1: Basic (table position)
public class Exercise1 {
	private final JdbcUtils jdbcUtils;

	public Exercise1(JdbcUtils jdbcUtils) {
		this.jdbcUtils = jdbcUtils;
	}

	// Question 1
	public void question1() throws Exception {
		jdbcUtils.isConnectedForTesting();
	}

	// Question 2
	public List<Position> getPositions() throws Exception {
		Connection connection = jdbcUtils.connect();
		String sql = "SELECT position_id, position_name FROM `position` ORDER BY position_id";
		List<Position> positions = new ArrayList<>();
		try (Statement statement = connection.createStatement(); ResultSet resultSet = statement.executeQuery(sql)) {
			while (resultSet.next()) {
				positions.add(new Position(resultSet.getInt("position_id"), resultSet.getString("position_name")));
			}
		}
		return positions;
	}

	// Question 3
	public void createPosition(String name) throws Exception {
		Connection connection = jdbcUtils.connect();
		String sql = "INSERT INTO `position` (position_name) VALUES (?)";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, name);
			statement.executeUpdate();
		}
	}

	// Question 4: đổi tên position id = 5 thành "Dev"
	public void updatePositionName(int id, String newName) throws Exception {
		Connection connection = jdbcUtils.connect();
		String sql = "UPDATE `position` SET position_name = ? WHERE position_id = ?";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, newName);
			statement.setInt(2, id);
			if (statement.executeUpdate() == 0) {
				throw new Exception("Cannot find position which has id = " + id);
			}
		}
	}

	// Question 5
	public void deletePosition(int id) throws Exception {
		Connection connection = jdbcUtils.connect();
		String sql = "DELETE FROM `position` WHERE position_id = ?";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			if (statement.executeUpdate() == 0) {
				throw new Exception("Cannot find position which has id = " + id);
			}
		}
	}
}
