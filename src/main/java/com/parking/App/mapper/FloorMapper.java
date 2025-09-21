package com.parking.App.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.parking.App.dto.FloorDTO;
import com.parking.App.entity.Floor;

@Component
public class FloorMapper {
	
	@Autowired
	private ModelMapper modelMapper;
	
	public Floor toEntity(FloorDTO dto) {
		return modelMapper.map(dto, Floor.class);
	}

	public FloorDTO toDTo(Floor entity) {
		return modelMapper.map(entity, FloorDTO.class);
	}
}



