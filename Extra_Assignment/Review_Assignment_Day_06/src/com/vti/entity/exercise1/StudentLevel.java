package com.vti.entity.exercise1;

// Hệ của sinh viên
public enum StudentLevel {
	DAI_HOC("Đại học", 4, 210), CAO_DANG("Cao đẳng", 3, 150);

	private final String displayName;
	private final int trainingYears;
	private final int requiredCredits;

	StudentLevel(String displayName, int trainingYears, int requiredCredits) {
		this.displayName = displayName;
		this.trainingYears = trainingYears;
		this.requiredCredits = requiredCredits;
	}

	public String getDisplayName() {
		return displayName;
	}

	public int getTrainingYears() {
		return trainingYears;
	}

	public int getRequiredCredits() {
		return requiredCredits;
	}
}
