package com.vti.entity.car;

public class Truck extends Car {
	private int weight;

	public Truck(int speed, double regularPrice, String color, int weight) {
		super(speed, regularPrice, color);
		this.weight = weight;
	}

	// weight > 2000 thì discount 10%, nếu không thì discount 20%
	@Override
	public double getSalePrice() {
		double discount = weight > 2000 ? 0.1 : 0.2;
		return super.getSalePrice() * (1 - discount);
	}
}
