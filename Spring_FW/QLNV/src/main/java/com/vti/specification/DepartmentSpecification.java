package com.vti.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.vti.entity.Account;
import com.vti.entity.Department;
import com.vti.form.DepartmentFilterForm;
import com.vti.utils.SearchUtils;

import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;

public class DepartmentSpecification {
	private DepartmentSpecification() {
	}

	public static Specification<Department> from(DepartmentFilterForm form) {
		return (root, query, builder) -> {
			List<Predicate> conditions = new ArrayList<>();
			if (SearchUtils.hasText(form.getSearch())) {
				conditions.add(builder.like(root.get("name"), SearchUtils.toLikePattern(form.getSearch()),
						SearchUtils.ESCAPE));
			}
			if (form.getHasAccount() != null) {
				Expression<List<Account>> accounts = root.get("accounts");
				conditions.add(form.getHasAccount() ? builder.isNotEmpty(accounts) : builder.isEmpty(accounts));
			}
			return builder.and(conditions.toArray(new Predicate[0]));
		};
	}
}
