package com.parking.App.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.parking.App.dto.FloorDTO;
import com.parking.App.service.FloorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/floors")
public class FloorController {
	
	@Autowired
	private FloorService floorService;

	@PostMapping("/add")
	public FloorDTO createFloor(@Valid @RequestBody FloorDTO floor) {
		FloorDTO createdFloor = floorService.addFloor(floor);
		return createdFloor;
	}

	@GetMapping("/")
	public List<FloorDTO> getAllFloor() {
		List<FloorDTO> floors = floorService.getAllFloors();
		return floors;
	}

	@GetMapping("/{floorId}")
	public ResponseEntity<FloorDTO> getFloorById(@PathVariable Long floorId) {
		Optional<FloorDTO> floorDtoOptional = Optional.of(floorService.getFloorById(floorId));

		ResponseEntity<FloorDTO> response = floorDtoOptional
				.map(employeeDto -> {
					return ResponseEntity.ok(employeeDto);
				})
				.orElseGet(() -> {
					return ResponseEntity.notFound().build();
				});
		return response;
	}

	@PutMapping("/{id}")
	public FloorDTO update(@PathVariable Long id,@Valid @RequestBody FloorDTO floor) {
		FloorDTO updatedShift = floorService.updateFloor(id, floor);
		return updatedShift;
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		floorService.deleteFloor(id);
	}
}
