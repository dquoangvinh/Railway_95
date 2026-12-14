package com.vti.frontend;

import com.vti.backend.businesslayer.AccountService;
import com.vti.backend.businesslayer.GroupService;
import com.vti.backend.datalayer.AccountRepository;
import com.vti.backend.datalayer.GroupRepository;
import com.vti.backend.presentationlayer.AccountController;
import com.vti.backend.presentationlayer.GroupController;
import com.vti.utils.JdbcUtils;

// Exercise 1 - Question 4 + Exercise 4: chạy menu demo các chức năng
public class Program {
	public static void main(String[] args) throws Exception {
		JdbcUtils jdbcUtils = new JdbcUtils();
		AccountRepository accountRepository = new AccountRepository(jdbcUtils);
		AccountController accountController = new AccountController(new AccountService(accountRepository));
		GroupController groupController = new GroupController(
				new GroupService(new GroupRepository(jdbcUtils), accountRepository));
		try {
			new Menu(accountController, groupController).show();
		} finally {
			jdbcUtils.disconnect();
		}
	}
}
