package com.vti.controller;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.vti.dto.DepartmentDto;
import com.vti.dto.PageDto;
import com.vti.form.DepartmentFilterForm;
import com.vti.form.DepartmentForm;
import com.vti.service.IDepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {
	private final IDepartmentService departmentService;

	public DepartmentController(IDepartmentService departmentService) {
		this.departmentService = departmentService;
	}

	@GetMapping
	public PageDto<DepartmentDto> getAllDepartments(@Valid @ModelAttribute DepartmentFilterForm form, Sort sort) {
		return departmentService.getAllDepartments(form, sort);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public DepartmentDto createDepartment(@Valid @RequestBody DepartmentForm form) {
		return departmentService.createDepartment(form);
	}

	@PutMapping("/{id}")
	public DepartmentDto updateDepartment(@PathVariable Integer id, @Valid @RequestBody DepartmentForm form) {
		return departmentService.updateDepartment(id, form);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteDepartment(@PathVariable Integer id) {
		departmentService.deleteDepartment(id);
	}
}
