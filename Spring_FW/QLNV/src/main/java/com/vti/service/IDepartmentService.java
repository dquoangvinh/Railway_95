package com.vti.service;

import org.springframework.data.domain.Sort;

import com.vti.dto.DepartmentDto;
import com.vti.dto.PageDto;
import com.vti.form.DepartmentFilterForm;
import com.vti.form.DepartmentForm;

public interface IDepartmentService {
	PageDto<DepartmentDto> getAllDepartments(DepartmentFilterForm form, Sort sort);

	DepartmentDto createDepartment(DepartmentForm form);

	DepartmentDto updateDepartment(Integer id, DepartmentForm form);

	void deleteDepartment(Integer id);
}
