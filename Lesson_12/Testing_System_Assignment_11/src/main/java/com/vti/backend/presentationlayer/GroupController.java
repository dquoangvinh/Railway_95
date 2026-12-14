package com.vti.backend.presentationlayer;

import java.util.List;

import com.vti.backend.businesslayer.IGroupService;
import com.vti.entity.Group;

public class GroupController {
	private static final int MAX_GROUP_NAME_LENGTH = 100;

	private final IGroupService service;

	public GroupController(IGroupService service) {
		this.service = service;
	}

	public List<Group> getListGroups() throws Exception {
		return service.getListGroups();
	}

	public Group getGroupByID(int id) throws Exception {
		AccountController.validateId(id);
		return service.getGroupByID(id);
	}

	public boolean isGroupExists(String name) throws Exception {
		AccountController.validateText(name, "Group name", MAX_GROUP_NAME_LENGTH);
		return service.isGroupExists(name);
	}

	public boolean isGroupExists(int id) throws Exception {
		AccountController.validateId(id);
		return service.isGroupExists(id);
	}

	public void createGroup(String name, int creatorId) throws Exception {
		AccountController.validateText(name, "Group name", MAX_GROUP_NAME_LENGTH);
		AccountController.validateId(creatorId);
		service.createGroup(name, creatorId);
	}

	public void updateGroupByID(int id, String newName) throws Exception {
		AccountController.validateId(id);
		AccountController.validateText(newName, "Group name", MAX_GROUP_NAME_LENGTH);
		service.updateGroupByID(id, newName);
	}

	public void deleteGroup(int id) throws Exception {
		AccountController.validateId(id);
		service.deleteGroup(id);
	}
}
