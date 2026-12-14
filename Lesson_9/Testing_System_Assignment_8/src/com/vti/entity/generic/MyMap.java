package com.vti.entity.generic;

// Exercise 3 - Question 6: lưu dữ liệu dạng key - value
public class MyMap<K, V> {
	private final K key;
	private final V value;

	public MyMap(K key, V value) {
		this.key = key;
		this.value = value;
	}

	public K getKey() {
		return key;
	}

	public V getValue() {
		return value;
	}

	@Override
	public String toString() {
		return "{" + key + "=" + value + "}";
	}
}
