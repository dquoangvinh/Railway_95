package com.vti.exception;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.TreeMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.vti.dto.ErrorResponse;

/** Day 7 - Question 1: gom mọi exception về 1 chỗ và trả về cùng 1 định dạng ErrorResponse. */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<Object> handleNotFound(NotFoundException ex, WebRequest request) {
		return build(HttpStatus.NOT_FOUND, new HttpHeaders(), ex.getMessage(), Map.of(), request);
	}

	@ExceptionHandler(InvalidDataException.class)
	public ResponseEntity<Object> handleInvalidData(InvalidDataException ex, WebRequest request) {
		return build(HttpStatus.BAD_REQUEST, new HttpHeaders(), ex.getMessage(), ex.getErrors(), request);
	}

	/** 2 request cùng lúc có thể cùng qua bước kiểm tra trùng, khi đó unique key của database chặn lại. */
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Object> handleDataIntegrity(DataIntegrityViolationException ex, WebRequest request) {
		log.warn("Vi phạm ràng buộc database", ex);
		return build(HttpStatus.CONFLICT, new HttpHeaders(), "Dữ liệu bị trùng hoặc vi phạm ràng buộc của database",
				Map.of(), request);
	}

	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<Object> handleAuthentication(AuthenticationException ex, WebRequest request) {
		String message = ex instanceof InvalidTokenException ? ex.getMessage()
				: ex instanceof BadCredentialsException ? "Username hoặc password không đúng"
						: "Bạn cần đăng nhập để dùng API này";
		return build(HttpStatus.UNAUTHORIZED, new HttpHeaders(), message, Map.of(), request);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<Object> handleAccessDenied(AccessDeniedException ex, WebRequest request) {
		return build(HttpStatus.FORBIDDEN, new HttpHeaders(), "Bạn không có quyền thực hiện chức năng này", Map.of(),
				request);
	}

	/** Lỗi ngoài dự kiến: ghi log đầy đủ, không trả chi tiết ra ngoài. */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handleOthers(Exception ex, WebRequest request) {
		log.error("Lỗi không xác định", ex);
		return build(HttpStatus.INTERNAL_SERVER_ERROR, new HttpHeaders(), "Có lỗi xảy ra ở server", Map.of(), request);
	}

	/** Mọi exception có sẵn của Spring MVC (sai URL, thiếu param, sai kiểu dữ liệu...) đều đi qua hàm này. */
	@Override
	protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers,
			HttpStatusCode status, WebRequest request) {
		Map<String, String> errors = new TreeMap<>();
		String message;
		if (ex instanceof MethodArgumentNotValidException e) {
			message = "Dữ liệu không hợp lệ";
			for (FieldError error : e.getBindingResult().getFieldErrors()) {
				String detail = error.isBindingFailure() ? "Sai kiểu dữ liệu: " + error.getRejectedValue()
						: error.getDefaultMessage();
				errors.merge(error.getField(), detail, (a, b) -> a + "; " + b);
			}
		} else if (ex instanceof MissingServletRequestParameterException e) {
			message = "Thiếu tham số: " + e.getParameterName();
		} else if (ex instanceof MethodArgumentTypeMismatchException e) {
			message = "Tham số " + e.getName() + " sai kiểu dữ liệu: " + e.getValue();
		} else if (ex instanceof TypeMismatchException e) {
			message = "Sai kiểu dữ liệu: " + e.getValue();
		} else if (ex instanceof HttpMessageNotReadableException) {
			message = "Body không đúng định dạng JSON hoặc có trường sai kiểu dữ liệu";
		} else if (ex instanceof NoResourceFoundException) {
			message = "Không tìm thấy URL này";
		} else if (ex instanceof HttpRequestMethodNotSupportedException e) {
			message = "URL này không hỗ trợ method " + e.getMethod();
		} else if (ex instanceof HttpMediaTypeNotSupportedException e) {
			message = "Không hỗ trợ Content-Type: " + e.getContentType();
		} else {
			message = HttpStatus.valueOf(status.value()).getReasonPhrase();
		}
		if (status.is5xxServerError()) {
			log.error("Lỗi Spring MVC", ex);
		}
		return build(status, headers, message, errors, request);
	}

	private ResponseEntity<Object> build(HttpStatusCode status, HttpHeaders headers, String message,
			Map<String, String> errors, WebRequest request) {
		String path = ((ServletWebRequest) request).getRequest().getRequestURI();
		ErrorResponse body = new ErrorResponse(LocalDateTime.now(), status.value(),
				HttpStatus.valueOf(status.value()).getReasonPhrase(), message, path, errors);
		return new ResponseEntity<>(body, headers, status);
	}
}
