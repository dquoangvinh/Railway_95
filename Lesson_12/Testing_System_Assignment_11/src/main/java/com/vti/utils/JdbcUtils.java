package com.vti.utils;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

// Exercise 5: JdbcUtils, các constant cấu hình trong file database.properties
public class JdbcUtils {
	private static final String PROPERTIES_FILE = "database.properties";

	private final Properties properties = new Properties();
	private Connection connection;

	public JdbcUtils() throws IOException {
		try (InputStream input = JdbcUtils.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
			if (input == null) {
				throw new IOException("Cannot find file " + PROPERTIES_FILE + "!");
			}
			properties.load(input);
		}
	}

	// Question 1
	public void isConnectedForTesting() throws Exception {
		try (Connection testConnection = DriverManager.getConnection(properties.getProperty("url"),
				properties.getProperty("username"), properties.getProperty("password"))) {
			System.out.println("Connect success!");
		} catch (SQLException e) {
			throw new Exception(properties.getProperty("message.connect.failed") + " " + e.getMessage(), e);
		}
	}

	// Question 2: đã có connection còn mở thì dùng lại, chưa có hoặc đã đóng thì mới connect
	public Connection connect() throws Exception {
		try {
			if (connection == null || connection.isClosed()) {
				Class.forName(properties.getProperty("driver"));
				connection = DriverManager.getConnection(properties.getProperty("url"),
						properties.getProperty("username"), properties.getProperty("password"));
			}
			return connection;
		} catch (ClassNotFoundException | SQLException e) {
			throw new Exception(properties.getProperty("message.connect.failed") + " " + e.getMessage(), e);
		}
	}

	// Question 3
	public void disconnect() throws Exception {
		try {
			if (connection != null && !connection.isClosed()) {
				connection.close();
			}
		} catch (SQLException e) {
			throw new Exception(properties.getProperty("message.disconnect.failed") + " " + e.getMessage(), e);
		}
	}
}
