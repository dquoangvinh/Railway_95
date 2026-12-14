package com.vti.backend.datalayer;

import java.util.List;

import com.vti.entity.Employee;
import com.vti.entity.Manager;

public interface IUserRepository {
	/** Question 2: lấy employee theo project. */
	List<Employee> getEmployeesByProjectId(int projectId) throws Exception;

	/** Question 3: lấy manager của tất cả project. */
	List<Manager> getManagers() throws Exception;

	/** Question 4: tìm manager theo email và password đã băm, không có thì trả về null. */
	Manager findManagerByEmailAndPassword(String email, String passwordHash) throws Exception;
}
