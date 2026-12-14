package com.vti.frontend;

import com.vti.entity.car.Car;
import com.vti.entity.car.Ford;
import com.vti.entity.car.Sedan;
import com.vti.entity.car.Truck;

// Exercise 1 - 5)
public class MyOwnAutoShop {
	public static void main(String[] args) {
		Car[] cars = { new Sedan(200, 30_000, "Black", 22), // a
				new Ford(180, 25_000, "White", 2023, 2_000), // b
				new Ford(190, 28_000, "Red", 2024, 3_000), // b
				new Car(150, 15_000, "Blue"), // c
				new Truck(120, 40_000, "Gray", 2500), new Truck(110, 35_000, "Green", 1800) };
		for (Car car : cars) { // d
			System.out.printf("%s -> sale price = %.2f%n", car, car.getSalePrice());
		}
	}
}
