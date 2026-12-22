package com.vti.utils;

import java.util.Map;
import java.util.Set;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.vti.exception.InvalidDataException;
import com.vti.form.PageForm;

public class PageUtils {
	private PageUtils() {
	}

	/** Chỉ cho sort theo các trường trong sortableFields. Không truyền sort thì sort theo id tăng dần. */
	public static Pageable toPageable(PageForm form, Sort sort, Set<String> sortableFields) {
		for (Sort.Order order : sort) {
			if (!sortableFields.contains(order.getProperty())) {
				throw new InvalidDataException(Map.of("sort", "Không hỗ trợ sort theo '" + order.getProperty()
						+ "'. Cú pháp: sort=trường,asc hoặc sort=trường,desc. Các trường dùng được: "
						+ String.join(", ", sortableFields.stream().sorted().toList())));
			}
		}
		// thêm id vào cuối để các dòng bằng nhau luôn có thứ tự cố định giữa các trang
		Sort finalSort = sort.getOrderFor("id") == null ? sort.and(Sort.by("id")) : sort;
		return PageRequest.of(form.getPage() - 1, form.getSize(), finalSort);
	}
}
