package com.vti.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Dữ liệu client gửi lên khi tạo hoặc sửa phòng ban. */
public class DepartmentForm {

	@NotBlank(message = "Tên phòng ban không được để trống")
	@Size(max = 30, message = "Tên phòng ban tối đa 30 ký tự")
	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
