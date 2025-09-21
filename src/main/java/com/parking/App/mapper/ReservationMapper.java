package com.parking.App.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.parking.App.dto.ReservationDTO;
import com.parking.App.entity.Floor;
import com.parking.App.entity.Reservation;
import com.parking.App.repository.FloorRepository;

@Component
public class ReservationMapper {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private FloorRepository floorRepository;

    public Reservation toEntity(ReservationDTO dto) {
        Reservation reservation = modelMapper.map(dto, Reservation.class);

        // Set the Floor entity from floorId
        if (dto.getFloorId() != null) {
            Floor floor = floorRepository.findById(dto.getFloorId())
                    .orElseThrow(() -> new RuntimeException("Floor not found with ID: " + dto.getFloorId()));
            reservation.setFloor(floor);
        }

        return reservation;
    }

    public ReservationDTO toDTO(Reservation entity) {
        ReservationDTO dto = modelMapper.map(entity, ReservationDTO.class);

        // Set floorId and floorNo from Floor entity
        if (entity.getFloor() != null) {
            dto.setFloorId(entity.getFloor().getId());
            dto.setFloorNo(entity.getFloor().getFloorNo());
        }

        // Set calculated duration
        dto.setDurationInHours(entity.getDurationInHours());

        return dto;
    }
}