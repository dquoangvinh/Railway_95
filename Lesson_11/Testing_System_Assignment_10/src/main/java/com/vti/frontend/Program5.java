package com.vti.frontend;

import java.sql.Connection;

import com.vti.utils.JdbcUtils;

// Exercise 5: JdbcUtils
public class Program5 {
	public static void main(String[] args) throws Exception {
		JdbcUtils jdbcUtils = new JdbcUtils();
		jdbcUtils.isConnectedForTesting();
		Connection first = jdbcUtils.connect();
		Connection second = jdbcUtils.connect();
		System.out.println("Gọi connect() 2 lần dùng chung 1 connection: " + (first == second));
		jdbcUtils.disconnect();
		System.out.println("Sau disconnect, connection đã đóng: " + first.isClosed());
		jdbcUtils.disconnect(); // chưa connect thì không làm gì
		System.out.println("Connect lại sau khi đóng tạo connection mới: " + (jdbcUtils.connect() != first));
		jdbcUtils.disconnect();
	}
}
