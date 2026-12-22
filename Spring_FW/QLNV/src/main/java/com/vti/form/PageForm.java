package com.vti.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Phân trang và search, dùng chung cho Account và Department. */
public class PageForm {

	@NotNull(message = "page không được để trống")
	@Min(value = 1, message = "page phải >= 1")
	private Integer page = 1;

	@NotNull(message = "size không được để trống")
	@Min(value = 5, message = "size phải >= 5")
	@Max(value = 20, message = "size phải <= 20")
	private Integer size = 5;

	/** Chỉ gồm chữ (kể cả tiếng Việt có dấu), số, khoảng trắng và các ký tự có trong email: @ . _ - */
	@Size(max = 50, message = "search tối đa 50 ký tự")
	@Pattern(regexp = "[\\p{L}\\p{M}\\p{N} @._-]*", message = "search không được chứa ký tự đặc biệt")
	private String search;

	public Integer getPage() {
		return page;
	}

	public void setPage(Integer page) {
		this.page = page;
	}

	public Integer getSize() {
		return size;
	}

	public void setSize(Integer size) {
		this.size = size;
	}

	public String getSearch() {
		return search;
	}

	public void setSearch(String search) {
		this.search = search;
	}
}
