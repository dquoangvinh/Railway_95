package com.vti.form;

import java.time.LocalDate;

import com.vti.entity.PositionName;
import com.vti.entity.Role;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;

/** Điều kiện lọc danh sách nhân viên. */
public class AccountFilterForm extends PageForm {

	@Min(value = 1, message = "departmentId phải >= 1")
	private Integer departmentId;

	private PositionName positionName;

	private Role role;

	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate minCreateDate;

	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate maxCreateDate;

	@AssertTrue(message = "minCreateDate không được sau maxCreateDate")
	public boolean isCreateDateRange() {
		return minCreateDate == null || maxCreateDate == null || !minCreateDate.isAfter(maxCreateDate);
	}

	public Integer getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Integer departmentId) {
		this.departmentId = departmentId;
	}

	public PositionName getPositionName() {
		return positionName;
	}

	public void setPositionName(PositionName positionName) {
		this.positionName = positionName;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public LocalDate getMinCreateDate() {
		return minCreateDate;
	}

	public void setMinCreateDate(LocalDate minCreateDate) {
		this.minCreateDate = minCreateDate;
	}

	public LocalDate getMaxCreateDate() {
		return maxCreateDate;
	}

	public void setMaxCreateDate(LocalDate maxCreateDate) {
		this.maxCreateDate = maxCreateDate;
	}
}
