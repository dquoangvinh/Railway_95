package com.vti.backend.businesslayer;

import java.util.List;

import com.vti.backend.datalayer.IAccountRepository;
import com.vti.backend.datalayer.IGroupRepository;
import com.vti.entity.Group;

public class GroupService implements IGroupService {
	private static final String NOT_FOUND = "Cannot find group which has id = ";
	private static final String NAME_EXISTS = "Group name is Exists!";

	private final IGroupRepository groupRepository;
	private final IAccountRepository accountRepository;

	public GroupService(IGroupRepository groupRepository, IAccountRepository accountRepository) {
		this.groupRepository = groupRepository;
		this.accountRepository = accountRepository;
	}

	@Override
	public List<Group> getListGroups() throws Exception {
		return groupRepository.getListGroups();
	}

	@Override
	public Group getGroupByID(int id) throws Exception {
		Group group = groupRepository.getGroupByID(id);
		if (group == null) {
			throw new Exception(NOT_FOUND + id);
		}
		return group;
	}

	@Override
	public boolean isGroupExists(String name) throws Exception {
		return groupRepository.isGroupExists(name);
	}

	@Override
	public boolean isGroupExists(int id) throws Exception {
		return groupRepository.isGroupExists(id);
	}

	@Override
	public void createGroup(String name, int creatorId) throws Exception {
		if (groupRepository.isGroupExists(name)) {
			throw new Exception(NAME_EXISTS);
		}
		if (!accountRepository.isAccountExists(creatorId)) {
			throw new Exception("Cannot find account which has id = " + creatorId);
		}
		groupRepository.createGroup(name, creatorId);
	}

	@Override
	public void updateGroupByID(int id, String newName) throws Exception {
		if (!groupRepository.isGroupExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		if (groupRepository.isGroupExists(newName)) {
			throw new Exception(NAME_EXISTS);
		}
		groupRepository.updateGroupByID(id, newName);
	}

	@Override
	public void deleteGroup(int id) throws Exception {
		if (!groupRepository.isGroupExists(id)) {
			throw new Exception(NOT_FOUND + id);
		}
		groupRepository.deleteGroup(id);
	}
}
