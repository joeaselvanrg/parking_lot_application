package com.parking.App.service;

import java.util.List;

import com.parking.App.dto.FloorDTO;

public interface FloorService {
    public List<FloorDTO> getAllFloors();
    
    public FloorDTO getFloorById(Long id);

    public FloorDTO addFloor(FloorDTO employee) ;
    
    public FloorDTO updateFloor(long id,FloorDTO employee);

    public void deleteFloor(Long id) ;
}
