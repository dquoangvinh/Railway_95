package com.vti.entity.generic;

// Exercise 3 - Question 8: key là id (int hoặc long), value là tên
public class Staff<K extends Number> extends MyMap<K, String> {
	public Staff(K id, String name) {
		super(id, name);
	}

	public K getId() {
		return getKey();
	}

	public String getName() {
		return getValue();
	}
}
