package com.vti.service;

import java.util.Map;
import java.util.Set;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vti.dto.DepartmentDto;
import com.vti.dto.PageDto;
import com.vti.entity.Department;
import com.vti.exception.InvalidDataException;
import com.vti.exception.NotFoundException;
import com.vti.form.DepartmentFilterForm;
import com.vti.form.DepartmentForm;
import com.vti.repository.IDepartmentRepository;
import com.vti.specification.DepartmentSpecification;
import com.vti.utils.PageUtils;

@Service
@Transactional
public class DepartmentService implements IDepartmentService {
	private static final Set<String> SORTABLE_FIELDS = Set.of("id", "name");

	private final IDepartmentRepository departmentRepository;
	private final ModelMapper modelMapper;

	public DepartmentService(IDepartmentRepository departmentRepository, ModelMapper modelMapper) {
		this.departmentRepository = departmentRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	@Transactional(readOnly = true)
	public PageDto<DepartmentDto> getAllDepartments(DepartmentFilterForm form, Sort sort) {
		Page<Department> page = departmentRepository.findAll(DepartmentSpecification.from(form),
				PageUtils.toPageable(form, sort, SORTABLE_FIELDS));
		return PageDto.of(page.map(this::toDto));
	}

	@Override
	public DepartmentDto createDepartment(DepartmentForm form) {
		String name = form.getName().strip();
		if (departmentRepository.existsByName(name)) {
			throw duplicatedName();
		}
		return toDto(departmentRepository.save(new Department(name)));
	}

	@Override
	public DepartmentDto updateDepartment(Integer id, DepartmentForm form) {
		Department department = findById(id);
		String name = form.getName().strip();
		if (departmentRepository.existsByNameAndIdNot(name, id)) {
			throw duplicatedName();
		}
		department.setName(name);
		return toDto(departmentRepository.save(department));
	}

	/** Account thuộc phòng này bị xóa theo (ON DELETE CASCADE ở khóa ngoại). */
	@Override
	public void deleteDepartment(Integer id) {
		departmentRepository.delete(findById(id));
	}

	private Department findById(Integer id) {
		return departmentRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Không tồn tại department có id = " + id));
	}

	private InvalidDataException duplicatedName() {
		return new InvalidDataException(Map.of("name", "Tên phòng ban đã tồn tại"));
	}

	private DepartmentDto toDto(Department department) {
		return modelMapper.map(department, DepartmentDto.class);
	}
}
