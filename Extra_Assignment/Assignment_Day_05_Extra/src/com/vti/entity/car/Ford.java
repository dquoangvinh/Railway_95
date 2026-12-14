package com.vti.entity.car;

public class Ford extends Car {
	private int year;
	private int manufacturerDiscount;

	public Ford(int speed, double regularPrice, String color, int year, int manufacturerDiscount) {
		super(speed, regularPrice, color);
		this.year = year;
		this.manufacturerDiscount = manufacturerDiscount;
	}

	// Lấy giá sale từ class Car rồi trừ đi manufacturerDiscount
	@Override
	public double getSalePrice() {
		return super.getSalePrice() - manufacturerDiscount;
	}

	public int getYear() {
		return year;
	}
}
