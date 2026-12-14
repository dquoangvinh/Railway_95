package com.vti.backend.businesslayer;

import java.util.List;

import com.vti.backend.datalayer.IUserRepository;
import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.utils.PasswordUtils;

/** Xử lý business logic. */
public class UserService implements IUserService {
	private final IUserRepository repository;

	public UserService(IUserRepository repository) {
		this.repository = repository;
	}

	@Override
	public List<Employee> getEmployeesByProjectId(int projectId) throws Exception {
		return repository.getEmployeesByProjectId(projectId);
	}

	@Override
	public List<Manager> getManagers() throws Exception {
		return repository.getManagers();
	}

	/** Băm password rồi so với database, sai thì báo chung 1 câu để không lộ email nào có tồn tại. */
	@Override
	public Manager loginManager(String email, String password) throws Exception {
		Manager manager = repository.findManagerByEmailAndPassword(email, PasswordUtils.sha256(password));
		if (manager == null) {
			throw new Exception("Email hoặc password không đúng, hoặc tài khoản không phải manager!");
		}
		return manager;
	}
}
