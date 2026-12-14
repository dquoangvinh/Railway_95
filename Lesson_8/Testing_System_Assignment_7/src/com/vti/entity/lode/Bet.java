package com.vti.entity.lode;

import java.io.Serializable;
import java.time.LocalDate;

// Thông tin 1 lần người dùng chơi lô đề
public class Bet implements Serializable {
	private static final long serialVersionUID = 1L;

	private final String username;
	private final LocalDate date;
	private final BetType type;
	private final String number;
	private final long amount;
	private boolean settled;
	private long winAmount;

	public Bet(String username, LocalDate date, BetType type, String number, long amount) {
		this.username = username;
		this.date = date;
		this.type = type;
		this.number = number;
		this.amount = amount;
	}

	public void settle(long winAmount) {
		this.settled = true;
		this.winAmount = winAmount;
	}

	public String getUsername() {
		return username;
	}

	public LocalDate getDate() {
		return date;
	}

	public BetType getType() {
		return type;
	}

	public String getNumber() {
		return number;
	}

	public long getAmount() {
		return amount;
	}

	public boolean isSettled() {
		return settled;
	}

	public long getWinAmount() {
		return winAmount;
	}

	@Override
	public String toString() {
		String status = settled ? (winAmount > 0 ? "Trúng " + winAmount : "Trượt") : "Chờ kết quả";
		return String.format("%s | %-2s | %s | cược %d | %s", date, type, number, amount, status);
	}
}
