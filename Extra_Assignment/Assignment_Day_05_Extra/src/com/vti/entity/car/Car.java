package com.vti.entity.car;

// Exercise 1: Kế thừa - class cha
public class Car {
	protected int speed;
	protected double regularPrice;
	protected String color;

	public Car(int speed, double regularPrice, String color) {
		this.speed = speed;
		this.regularPrice = regularPrice;
		this.color = color;
	}

	public double getSalePrice() {
		return regularPrice;
	}

	@Override
	public String toString() {
		return getClass().getSimpleName() + " [speed=" + speed + ", regularPrice=" + regularPrice + ", color=" + color
				+ "]";
	}
}
