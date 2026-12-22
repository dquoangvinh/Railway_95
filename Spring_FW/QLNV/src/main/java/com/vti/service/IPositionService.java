package com.vti.service;

import java.util.List;

import com.vti.dto.PositionDto;

public interface IPositionService {
	List<PositionDto> getAllPositions();

	void deletePosition(Integer id);
}
