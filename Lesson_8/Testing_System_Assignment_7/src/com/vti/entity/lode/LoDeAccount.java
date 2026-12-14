package com.vti.entity.lode;

import java.io.Serializable;

public class LoDeAccount implements Serializable {
	private static final long serialVersionUID = 1L;

	private final String username;
	private final String password;
	private final String fullName;
	private final Role role;
	private long balance;

	public LoDeAccount(String username, String password, String fullName, Role role) {
		this.username = username;
		this.password = password;
		this.fullName = fullName;
		this.role = role;
	}

	public boolean checkPassword(String inputPassword) {
		return password.equals(inputPassword);
	}

	public void deposit(long amount) {
		balance += amount;
	}

	public void withdraw(long amount) {
		balance -= amount;
	}

	public String getUsername() {
		return username;
	}

	public String getFullName() {
		return fullName;
	}

	public Role getRole() {
		return role;
	}

	public long getBalance() {
		return balance;
	}
}
