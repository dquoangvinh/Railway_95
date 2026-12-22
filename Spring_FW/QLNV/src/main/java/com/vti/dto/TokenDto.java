package com.vti.dto;

public record TokenDto(String token, String type, long expiresInSeconds) {
}
