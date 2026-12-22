package com.vti.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "`Position`")
public class Position {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PositionID")
	private Integer id;

	/** EnumType.STRING: lưu tên hằng. Mặc định ORDINAL lưu số thứ tự, đổi thứ tự enum là sai dữ liệu. */
	@Enumerated(EnumType.STRING)
	@Column(name = "PositionName", nullable = false, unique = true)
	private PositionName name;

	public Position() {
	}

	public Position(PositionName name) {
		this.name = name;
	}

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
