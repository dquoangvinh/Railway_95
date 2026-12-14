package com.vti.backend.businesslayer;

import java.util.List;

import com.vti.entity.Employee;
import com.vti.entity.Manager;

public interface IUserService {
	List<Employee> getEmployeesByProjectId(int projectId) throws Exception;

	List<Manager> getManagers() throws Exception;

	Manager loginManager(String email, String password) throws Exception;
}
