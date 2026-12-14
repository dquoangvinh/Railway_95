package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Set;

public final class Validator {
	// uuuu + STRICT để chặn ngày không tồn tại như 31/02/2024
	public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/uuuu")
			.withResolverStyle(ResolverStyle.STRICT);
	public static final Set<String> DISPLAY_FORMATS = Set.of("QRCODE", "BARCODE", "ORIGINAL");
	// Đúng 6 ký tự gồm chữ và số, phải có ít nhất 1 chữ cái và 1 chữ số
	private static final String CODE_REGEX = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6}$";

	private Validator() {
	}

	public static boolean isValidDate(String value) {
		return parseDate(value) != null;
	}

	public static LocalDate parseDate(String value) {
		try {
			return LocalDate.parse(value, DATE_FORMAT);
		} catch (DateTimeParseException e) {
			return null;
		}
	}

	public static boolean isValidDisplayFormat(String value) {
		return value != null && DISPLAY_FORMATS.contains(value.toUpperCase());
	}

	public static boolean isValidCode(String value) {
		return value != null && value.matches(CODE_REGEX);
	}

	public static boolean isNotBlank(String value) {
		return value != null && !value.isBlank();
	}
}
