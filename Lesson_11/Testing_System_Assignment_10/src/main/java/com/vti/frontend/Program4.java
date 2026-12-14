package com.vti.frontend;

import com.vti.backend.Exercise4;
import com.vti.utils.JdbcUtils;

// Exercise 4: Transaction - xóa nhân viên phòng ban 3 rồi xóa phòng ban 3
public class Program4 {
	public static void main(String[] args) throws Exception {
		JdbcUtils jdbcUtils = new JdbcUtils();
		try {
			new Exercise4(jdbcUtils).deleteDepartmentWithAccounts(3);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			jdbcUtils.disconnect();
		}
	}
}
