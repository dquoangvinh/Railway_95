package com.vti.utils;

public class SearchUtils {
	public static final char ESCAPE = '!';

	private SearchUtils() {
	}

	public static boolean hasText(String value) {
		return value != null && !value.isBlank();
	}

	/** Dấu _ có trong email nhưng là ký tự đại diện của LIKE, nên phải escape để tìm đúng dấu _. */
	public static String toLikePattern(String search) {
		return "%" + search.strip().replace("_", ESCAPE + "_") + "%";
	}
}
