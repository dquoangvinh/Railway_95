package com.vti.config.security;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.vti.exception.InvalidTokenException;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

/** Tạo và kiểm tra JWT. */
@Service
public class JwtService {
	private final SecretKey key;
	private final Duration expiration;

	public JwtService(@Value("${jwt.secret}") String secret,
			@Value("${jwt.expiration-minutes}") long expirationMinutes) {
		this.key = secret.isBlank() ? Jwts.SIG.HS256.key().build()
				: Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.expiration = Duration.ofMinutes(expirationMinutes);
	}

	public Duration getExpiration() {
		return expiration;
	}

	public String createToken(String username) {
		Instant now = Instant.now();
		return Jwts.builder()
				.subject(username)
				.issuedAt(Date.from(now))
				.expiration(Date.from(now.plus(expiration)))
				.signWith(key)
				.compact();
	}

	/** Kiểm tra chữ ký và hạn dùng, trả về username trong token. */
	public String getUsername(String token) {
		try {
			return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
		} catch (ExpiredJwtException e) {
			throw new InvalidTokenException("Token đã hết hạn, hãy đăng nhập lại");
		} catch (JwtException | IllegalArgumentException e) {
			throw new InvalidTokenException("Token không hợp lệ");
		}
	}
}
