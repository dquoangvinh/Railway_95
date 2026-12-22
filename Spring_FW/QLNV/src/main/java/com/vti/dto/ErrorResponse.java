package com.vti.dto;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonFormat;

/** Định dạng chung của mọi lỗi. errors chứa lỗi theo từng trường, rỗng nếu không có. */
public record ErrorResponse(@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime timestamp, int status,
		String error, String message, String path, Map<String, String> errors) {
}
