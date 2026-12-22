package com.vti.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.vti.dto.PositionDto;
import com.vti.service.IPositionService;

@RestController
@RequestMapping("/api/v1/positions")
public class PositionController {
	private final IPositionService positionService;

	public PositionController(IPositionService positionService) {
		this.positionService = positionService;
	}

	@GetMapping
	public List<PositionDto> getAllPositions() {
		return positionService.getAllPositions();
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deletePosition(@PathVariable Integer id) {
		positionService.deletePosition(id);
	}
}
