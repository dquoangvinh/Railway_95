package com.vti.dto;

import java.util.List;

import org.springframework.data.domain.Page;

/** Kết quả phân trang. page bắt đầu từ 1, trong khi Page của Spring bắt đầu từ 0. */
public record PageDto<T>(List<T> content, int page, int size, long totalElements, int totalPages) {

	public static <T> PageDto<T> of(Page<T> page) {
		return new PageDto<>(page.getContent(), page.getNumber() + 1, page.getSize(), page.getTotalElements(),
				page.getTotalPages());
	}
}
