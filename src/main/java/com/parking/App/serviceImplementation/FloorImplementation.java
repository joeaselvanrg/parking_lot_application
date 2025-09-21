package com.parking.App.serviceImplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parking.App.dto.FloorDTO;
import com.parking.App.entity.Floor;
import com.parking.App.exception.FloorNotFoundException;
import com.parking.App.mapper.FloorMapper;
import com.parking.App.repository.FloorRepository;
import com.parking.App.service.FloorService;

import jakarta.transaction.Transactional;

@Service
public class FloorImplementation implements FloorService{
	
	@Autowired
	FloorRepository floorRepository;
	
	@Autowired
	FloorMapper mapper;

	@Override
	public List<FloorDTO> getAllFloors() {
		List<Floor> floors = floorRepository.findAll();
        if (floors.isEmpty()) {
            throw new FloorNotFoundException("No Floors found.");
        }
        List<FloorDTO> floorDtos = floors.stream().map(mapper::toDTo).collect(Collectors.toList());
        return floorDtos;
	}
	
	@Override
	public FloorDTO getFloorById(Long id) {
		  Floor floor = floorRepository.findById(id)
	                .orElseThrow(() -> new FloorNotFoundException("Employee not found with ID: " + id));
	        return mapper.toDTo(floor);
	}

	@Override
	@Transactional
	public FloorDTO addFloor(FloorDTO floorDto) {
		Floor floor = mapper.toEntity(floorDto);
        Floor savedFloor = floorRepository.save(floor);
        return mapper.toDTo(savedFloor);
	}

	@Override
	public FloorDTO updateFloor(long id, FloorDTO updatedFloor) {
		Floor existing = floorRepository.findById(id)
                .orElseThrow(() -> new FloorNotFoundException("Floor not found with ID: " + id));

        updatedFloor.setId(id);
        return mapper.toDTo(floorRepository.save(mapper.toEntity(updatedFloor)));
	}

	@Override
	public void deleteFloor(Long id) {
		if (!floorRepository.existsById(id)) {
			throw new FloorNotFoundException("Cannot delete.Floor not found for ID: " + id);
		}
		floorRepository.deleteById(id);
	}

}
