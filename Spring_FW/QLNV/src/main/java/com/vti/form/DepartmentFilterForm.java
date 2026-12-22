package com.vti.form;

/** Điều kiện lọc danh sách phòng ban. */
public class DepartmentFilterForm extends PageForm {

	/** true: phòng đang có nhân viên, false: phòng trống. */
	private Boolean hasAccount;

	public Boolean getHasAccount() {
		return hasAccount;
	}

	public void setHasAccount(Boolean hasAccount) {
		this.hasAccount = hasAccount;
	}
}
