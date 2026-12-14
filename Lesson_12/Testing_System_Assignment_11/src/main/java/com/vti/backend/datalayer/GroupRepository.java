package com.vti.backend.datalayer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Account;
import com.vti.entity.Group;
import com.vti.utils.JdbcUtils;

// Exercise 5: làm tương tự với entity Group
public class GroupRepository extends BaseRepository implements IGroupRepository {
	private static final String SELECT_GROUP = "SELECT g.group_id, g.group_name, g.create_date AS group_create_date, "
			+ "a.account_id, a.email, a.username, a.full_name, a.create_date, d.department_id, d.department_name, "
			+ "p.position_id, p.position_name FROM `group` g "
			+ "LEFT JOIN `account` a ON g.creator_id = a.account_id "
			+ "LEFT JOIN department d ON a.department_id = d.department_id "
			+ "LEFT JOIN `position` p ON a.position_id = p.position_id ";

	public GroupRepository(JdbcUtils jdbcUtils) {
		super(jdbcUtils);
	}

	@Override
	public List<Group> getListGroups() throws Exception {
		List<Group> groups = new ArrayList<>();
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(SELECT_GROUP + "ORDER BY g.group_id");
					ResultSet resultSet = statement.executeQuery()) {
				while (resultSet.next()) {
					groups.add(toGroup(resultSet));
				}
			}
		} catch (SQLException e) {
			throw toException(e);
		}
		return groups;
	}

	@Override
	public Group getGroupByID(int id) throws Exception {
		try {
			Connection connection = jdbcUtils.connect();
			try (PreparedStatement statement = connection.prepareStatement(SELECT_GROUP + "WHERE g.group_id = ?")) {
				statement.setInt(1, id);
				try (ResultSet resultSet = statement.executeQuery()) {
					return resultSet.next() ? toGroup(resultSet) : null;
				}
			}
		} catch (SQLException e) {
			throw toException(e);
		}
	}

	@Override
	public boolean isGroupExists(String name) throws Exception {
		return exists("SELECT 1 FROM `group` WHERE group_name = ?", name);
	}

	@Override
	public boolean isGroupExists(int id) throws Exception {
		return exists("SELECT 1 FROM `group` WHERE group_id = ?", id);
	}

	@Override
	public void createGroup(String name, int creatorId) throws Exception {
		executeUpdate("INSERT INTO `group` (group_name, creator_id, create_date) VALUES (?, ?, NOW())", name,
				creatorId);
	}

	@Override
	public void updateGroupByID(int id, String newName) throws Exception {
		executeUpdate("UPDATE `group` SET group_name = ? WHERE group_id = ?", newName, id);
	}

	// Xóa thành viên trong group_account trước rồi mới xóa group, lỗi thì rollback
	@Override
	public void deleteGroup(int id) throws Exception {
		try {
			Connection connection = jdbcUtils.connect();
			boolean oldAutoCommit = connection.getAutoCommit();
			connection.setAutoCommit(false);
			try (PreparedStatement deleteMembers = connection
					.prepareStatement("DELETE FROM group_account WHERE group_id = ?");
					PreparedStatement deleteGroup = connection.prepareStatement("DELETE FROM `group` WHERE group_id = ?")) {
				deleteMembers.setInt(1, id);
				deleteMembers.executeUpdate();
				deleteGroup.setInt(1, id);
				deleteGroup.executeUpdate();
				connection.commit();
			} catch (SQLException e) {
				connection.rollback();
				throw e;
			} finally {
				connection.setAutoCommit(oldAutoCommit);
			}
		} catch (SQLException e) {
			throw toException(e);
		}
	}

	private static Group toGroup(ResultSet resultSet) throws SQLException {
		resultSet.getInt("account_id");
		Account creator = resultSet.wasNull() ? null : AccountRepository.toAccount(resultSet);
		Timestamp createDate = resultSet.getTimestamp("group_create_date");
		return new Group(resultSet.getInt("group_id"), resultSet.getString("group_name"), creator,
				createDate == null ? null : createDate.toLocalDateTime());
	}
}
