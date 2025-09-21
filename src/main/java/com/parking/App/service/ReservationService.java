package com.parking.App.service;

import java.time.LocalDateTime;
import java.util.List;

import com.parking.App.dto.ReservationDTO;

public interface ReservationService {

    /**
     * Reserve a slot for a given time range
     * 
     * @param reservationDTO the reservation details
     * @return the created reservation
     */
    ReservationDTO reserveSlot(ReservationDTO reservationDTO);

    /**
     * Get all reservations
     * 
     * @return list of all reservations
     */
    List<ReservationDTO> getAllReservations();

    /**
     * Get reservation details by ID
     * 
     * @param id the reservation ID
     * @return the reservation details
     */
    ReservationDTO getReservationById(Long id);

    /**
     * Cancel a reservation
     * 
     * @param id the reservation ID to cancel
     */
    void cancelReservation(Long id);

    /**
     * List available slots for a given time range and floor
     * 
     * @param floorId     the floor ID
     * @param vehicleType the vehicle type (2 or 4)
     * @param startTime   the start time
     * @param endTime     the end time
     * @return list of available slot numbers
     */
    List<Integer> getAvailableSlots(Long floorId, Integer vehicleType, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * Get reservations by vehicle number
     * 
     * @param vehicleNumber the vehicle number
     * @return list of reservations for the vehicle
     */
    List<ReservationDTO> getReservationsByVehicleNumber(String vehicleNumber);

    /**
     * Get reservations by customer name
     * 
     * @param customerName the customer name
     * @return list of reservations for the customer
     */
    List<ReservationDTO> getReservationsByCustomerName(String customerName);

    /**
     * Get reservations by phone number
     * 
     * @param phoneNumber the phone number
     * @return list of reservations for the phone number
     */
    List<ReservationDTO> getReservationsByPhoneNumber(String phoneNumber);

    /**
     * Check if a slot is available for the given time range
     * 
     * @param floorId    the floor ID
     * @param slotNumber the slot number
     * @param startTime  the start time
     * @param endTime    the end time
     * @return true if available, false otherwise
     */
    boolean isSlotAvailable(Long floorId, Integer slotNumber, LocalDateTime startTime, LocalDateTime endTime);
}