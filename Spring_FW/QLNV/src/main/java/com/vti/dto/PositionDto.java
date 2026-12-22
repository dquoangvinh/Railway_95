package com.vti.dto;

import com.vti.entity.PositionName;

/** Dữ liệu vị trí trả về cho client. */
public class PositionDto {

	private Integer id;

	private PositionName name;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public PositionName getName() {
		return name;
	}

	public void setName(PositionName name) {
		this.name = name;
	}
}
