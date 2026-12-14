package com.vti.entity.car;

public class Sedan extends Car {
	private int length; // feet

	public Sedan(int speed, double regularPrice, String color, int length) {
		super(speed, regularPrice, color);
		this.length = length;
	}

	// length > 20 feet thì discount 5%, nếu không discount 10%
	@Override
	public double getSalePrice() {
		double discount = length > 20 ? 0.05 : 0.1;
		return super.getSalePrice() * (1 - discount);
	}
}
