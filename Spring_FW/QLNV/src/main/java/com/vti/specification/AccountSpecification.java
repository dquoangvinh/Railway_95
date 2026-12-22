package com.vti.specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.vti.entity.Account;
import com.vti.form.AccountFilterForm;
import com.vti.utils.SearchUtils;

import jakarta.persistence.criteria.Predicate;

public class AccountSpecification {
	private AccountSpecification() {
	}

	/** search tìm theo email, username, fullname, tên phòng (OR). Các điều kiện filter nối với nhau bằng AND. */
	public static Specification<Account> from(AccountFilterForm form) {
		return (root, query, builder) -> {
			List<Predicate> conditions = new ArrayList<>();
			if (SearchUtils.hasText(form.getSearch())) {
				String pattern = SearchUtils.toLikePattern(form.getSearch());
				conditions.add(builder.or(
						builder.like(root.get("email"), pattern, SearchUtils.ESCAPE),
						builder.like(root.get("username"), pattern, SearchUtils.ESCAPE),
						builder.like(root.get("fullname"), pattern, SearchUtils.ESCAPE),
						builder.like(root.get("department").get("name"), pattern, SearchUtils.ESCAPE)));
			}
			if (form.getDepartmentId() != null) {
				conditions.add(builder.equal(root.get("department").get("id"), form.getDepartmentId()));
			}
			if (form.getPositionName() != null) {
				conditions.add(builder.equal(root.get("position").get("name"), form.getPositionName()));
			}
			if (form.getRole() != null) {
				conditions.add(builder.equal(root.get("role"), form.getRole()));
			}
			LocalDate min = form.getMinCreateDate();
			if (min != null) {
				conditions.add(builder.greaterThanOrEqualTo(root.get("createDate"), min.atStartOfDay()));
			}
			LocalDate max = form.getMaxCreateDate();
			if (max != null) {
				// nhỏ hơn 0h ngày hôm sau, để lấy trọn cả ngày max
				conditions.add(builder.lessThan(root.get("createDate"), max.plusDays(1).atStartOfDay()));
			}
			return builder.and(conditions.toArray(new Predicate[0]));
		};
	}
}
