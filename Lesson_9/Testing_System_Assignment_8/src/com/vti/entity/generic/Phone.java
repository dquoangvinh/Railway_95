package com.vti.entity.generic;

// Exercise 3 - Question 7: key là email / số thứ tự / tên người dùng, value là số điện thoại
public class Phone<K> extends MyMap<K, String> {
	public Phone(K key, String phoneNumber) {
		super(key, phoneNumber);
	}

	public String getPhoneNumber() {
		return getValue();
	}
}
