package entities;

import java.time.LocalDate;

import utils.ConsoleInput;
import utils.Validator;

public abstract class Benefit {
	private String name;
	private String thumbnailUrl;
	private LocalDate startDate;
	private LocalDate endDate; // null: không có ngày hết hạn

	public void input() {
		name = ConsoleInput.inputNotBlank("Name: ");
		thumbnailUrl = ConsoleInput.inputNotBlank("Thumbnail url: ");
		startDate = ConsoleInput.inputDate("Start date (dd/MM/yyyy): ");
		while (true) {
			endDate = ConsoleInput.inputOptionalDate("End date (dd/MM/yyyy, bỏ trống nếu không có): ");
			if (endDate == null || !endDate.isBefore(startDate)) {
				break;
			}
			System.out.println("End date không được trước start date!");
		}
	}

	// Hết hạn khi endDate khác null và endDate <= ngày hiện tại
	public boolean isExpired(LocalDate today) {
		return endDate != null && !endDate.isAfter(today);
	}

	// Còn hiệu lực khi endDate null hoặc endDate > ngày hiện tại
	public boolean isAvailable(LocalDate today) {
		return !isExpired(today);
	}

	public String getName() {
		return name;
	}

	public String getThumbnailUrl() {
		return thumbnailUrl;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	@Override
	public String toString() {
		return String.format("name: %s,    thumbnail: %s,    startDate: %s,  endDate: %s", name, thumbnailUrl,
				startDate.format(Validator.DATE_FORMAT), endDate == null ? "" : endDate.format(Validator.DATE_FORMAT));
	}
}
