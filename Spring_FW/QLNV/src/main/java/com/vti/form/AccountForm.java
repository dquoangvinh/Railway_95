package com.vti.form;

import java.time.LocalDate;

import com.vti.entity.Role;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

/** Các trường chung khi tạo và sửa nhân viên. Các điều kiện cần đọc database nằm ở AccountService. */
public class AccountForm {

	@NotBlank(message = "Email không được để trống")
	@Email(message = "Email không đúng định dạng")
	@Size(max = 50, message = "Email tối đa 50 ký tự")
	private String email;

	@NotBlank(message = "Username không được để trống")
	@Size(min = 6, max = 50, message = "Username phải từ 6 đến 50 ký tự")
	private String username;

	@NotBlank(message = "Fullname không được để trống")
	@Size(max = 50, message = "Fullname tối đa 50 ký tự")
	private String fullname;

	/** Gán vào phòng ban đã có. */
	private Integer departmentId;

	/** Tạo phòng ban mới rồi gán vào. */
	@Size(max = 30, message = "Tên phòng ban tối đa 30 ký tự")
	private String departmentName;

	@NotNull(message = "positionId không được để trống")
	private Integer positionId;

	@PastOrPresent(message = "createDate không được lớn hơn ngày hiện tại")
	private LocalDate createDate;

	private Role role;

	@AssertTrue(message = "Phải nhập đúng 1 trong 2: departmentId hoặc departmentName")
	public boolean isDepartment() {
		boolean hasName = departmentName != null && !departmentName.isBlank();
		return (departmentId != null) != hasName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public Integer getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Integer departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public Integer getPositionId() {
		return positionId;
	}

	public void setPositionId(Integer positionId) {
		this.positionId = positionId;
	}

	public LocalDate getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDate createDate) {
		this.createDate = createDate;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}
}
