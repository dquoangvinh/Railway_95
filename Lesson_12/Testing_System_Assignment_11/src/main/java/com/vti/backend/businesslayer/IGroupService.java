package com.vti.backend.businesslayer;

import java.util.List;

import com.vti.entity.Group;

public interface IGroupService {
	List<Group> getListGroups() throws Exception;

	Group getGroupByID(int id) throws Exception;

	boolean isGroupExists(String name) throws Exception;

	boolean isGroupExists(int id) throws Exception;

	void createGroup(String name, int creatorId) throws Exception;

	void updateGroupByID(int id, String newName) throws Exception;

	void deleteGroup(int id) throws Exception;
}
