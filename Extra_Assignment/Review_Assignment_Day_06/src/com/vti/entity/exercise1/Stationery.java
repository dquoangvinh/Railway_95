package com.vti.entity.exercise1;

// Văn phòng phẩm phát cho lớp tín chỉ
public class Stationery {
	private final String name;
	private int quantity;

	public Stationery(String name, int quantity) {
		this.name = name;
		this.quantity = quantity;
	}

	public boolean handOut(CreditClass creditClass, int amount) {
		if (amount > quantity) {
			System.out.println("Không đủ " + name + " (còn " + quantity + ")");
			return false;
		}
		quantity -= amount;
		System.out.println("Phát " + amount + " " + name + " cho lớp " + creditClass.getName() + ", còn " + quantity);
		return true;
	}
}
