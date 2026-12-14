package entities;

import utils.ConsoleInput;

public class TelephoneConsultant extends Benefit {
	private int duration; // phút

	@Override
	public void input() {
		super.input();
		duration = ConsoleInput.inputPositiveInt("Duration (phút): ");
	}

	public int getDuration() {
		return duration;
	}

	@Override
	public String toString() {
		return super.toString() + ",    duration: " + duration;
	}
}
