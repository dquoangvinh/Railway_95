package com.vti.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vti.dto.PositionDto;
import com.vti.entity.Position;
import com.vti.exception.NotFoundException;
import com.vti.repository.IPositionRepository;

@Service
@Transactional
public class PositionService implements IPositionService {
	private final IPositionRepository positionRepository;
	private final ModelMapper modelMapper;

	public PositionService(IPositionRepository positionRepository, ModelMapper modelMapper) {
		this.positionRepository = positionRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PositionDto> getAllPositions() {
		return positionRepository.findAll().stream()
				.map(position -> modelMapper.map(position, PositionDto.class))
				.toList();
	}

	/** Account giữ vị trí này bị xóa theo (ON DELETE CASCADE ở khóa ngoại). */
	@Override
	public void deletePosition(Integer id) {
		Position position = positionRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Không tồn tại position có id = " + id));
		positionRepository.delete(position);
	}
}
