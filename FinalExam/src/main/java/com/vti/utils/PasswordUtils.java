package com.vti.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/** Băm password bằng SHA-256 (hex), khớp với hàm SHA2(password, 256) của MySQL trong file sql. */
public final class PasswordUtils {
	private PasswordUtils() {
	}

	public static String sha256(String password) {
		try {
			byte[] hash = MessageDigest.getInstance("SHA-256").digest(password.getBytes(StandardCharsets.UTF_8));
			return HexFormat.of().formatHex(hash);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("JVM không hỗ trợ SHA-256", e);
		}
	}
}
