package com.vti.entity.exercise1;

// Phòng học có bàn ghế
public class Classroom {
	private final String name;
	private final int tables;
	private final int chairs;

	public Classroom(String name, int tables, int chairs) {
		this.name = name;
		this.tables = tables;
		this.chairs = chairs;
	}

	// Số chỗ ngồi = số ghế (mỗi bàn tối đa 2 ghế)
	public int getSeats() {
		return Math.min(chairs, tables * 2);
	}

	public String getName() {
		return name;
	}
}
