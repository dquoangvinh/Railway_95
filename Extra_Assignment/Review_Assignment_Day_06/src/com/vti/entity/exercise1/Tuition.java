package com.vti.entity.exercise1;

// Học phí tính theo số tín chỉ đăng ký, mỗi hệ có đơn giá khác nhau
public final class Tuition {
	public static final long PRICE_PER_CREDIT_DAI_HOC = 500_000;
	public static final long PRICE_PER_CREDIT_CAO_DANG = 350_000;

	private Tuition() {
	}

	public static long calculate(Student student) {
		long price = student.getLevel() == StudentLevel.DAI_HOC ? PRICE_PER_CREDIT_DAI_HOC : PRICE_PER_CREDIT_CAO_DANG;
		return price * student.getRegisteredCredits();
	}

	public static long debt(Student student) {
		return Math.max(0, calculate(student) - student.getPaidTuition());
	}
}
