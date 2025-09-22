package com.parking.App.service;

import java.time.LocalDateTime;
import java.util.List;
import com.parking.App.dto.ReservationDTO;

public interface ReservationService {
    ReservationDTO reserveSlot(ReservationDTO reservationDTO);
    
    List<ReservationDTO> getAllReservations();
    
    ReservationDTO getReservationById(Long id);
    
    void cancelReservation(Long id);
    
    List<Integer> getAvailableSlots(Long floorId, Integer vehicleType, 
        LocalDateTime startTime, LocalDateTime endTime);
    
    List<ReservationDTO> getReservationsByVehicleNumber(String vehicleNumber);
    
    List<ReservationDTO> getReservationsByCustomerName(String customerName);
    
    List<ReservationDTO> getReservationsByPhoneNumber(String phoneNumber);
    
    boolean isSlotAvailable(Long floorId, Integer slotNumber, 
        LocalDateTime startTime, LocalDateTime endTime);
}