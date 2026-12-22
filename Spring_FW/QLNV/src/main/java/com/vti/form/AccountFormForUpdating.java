package com.vti.form;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Sửa nhân viên: không gửi password thì giữ password cũ. */
public class AccountFormForUpdating extends AccountForm {

	@Size(min = 6, max = 50, message = "Password phải từ 6 đến 50 ký tự")
	@Pattern(regexp = "[\\x21-\\x7E]*", message = "Password chỉ gồm chữ không dấu, số và ký hiệu, không có khoảng trắng")
	private String password;

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
