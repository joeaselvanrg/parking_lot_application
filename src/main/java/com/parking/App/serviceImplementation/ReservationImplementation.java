package com.parking.App.serviceImplementation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parking.App.dto.ReservationDTO;
import com.parking.App.entity.Floor;
import com.parking.App.entity.Reservation;
import com.parking.App.entity.VehicleType;
import com.parking.App.exception.DuplicateReservationException;
import com.parking.App.exception.FloorNotFoundException;
import com.parking.App.mapper.ReservationMapper;
import com.parking.App.repository.FloorRepository;
import com.parking.App.repository.ReservationRepository;
import com.parking.App.service.ReservationService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ReservationImplementation implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private FloorRepository floorRepository;

    @Autowired
    private ReservationMapper reservationMapper;

    @Override
    public ReservationDTO reserveSlot(ReservationDTO reservationDTO) {
        validateReservationBusinessRules(reservationDTO);

        validateNoDuplicateReservation(reservationDTO);

        Integer availableSlot = findAvailableSlot(reservationDTO.getFloorId(),
                reservationDTO.getVehicleType(),
                reservationDTO.getStartTime(),
                reservationDTO.getEndTime());

        if (availableSlot == null) {
            throw new RuntimeException("No available slots for " + reservationDTO.getVehicleType() +
                    " on floor " + reservationDTO.getFloorId() +
                    " for the requested time period");
        }

        reservationDTO.setSlotNumber(availableSlot);

        Reservation reservation = reservationMapper.toEntity(reservationDTO);

        reservation.calculateCost();

        Reservation savedReservation = reservationRepository.save(reservation);

        return reservationMapper.toDTO(savedReservation);
    }

    @Override
    public List<ReservationDTO> getAllReservations() {
        List<Reservation> reservations = reservationRepository.findAll();
        if (reservations.isEmpty()) {
            throw new RuntimeException("No reservations found");
        }
        return reservations.stream()
                .map(reservationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ReservationDTO getReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with ID: " + id));
        return reservationMapper.toDTO(reservation);
    }

    @Override
    public void cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with ID: " + id));

        
        if (reservation.getStartTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Cannot cancel a reservation that has already started");
        }

        reservationRepository.deleteById(id);
    }

    @Override
    public List<Integer> getAvailableSlots(Long floorId, Integer vehicleType,
            LocalDateTime startTime, LocalDateTime endTime) {
        
        VehicleType vType = VehicleType.fromWheels(vehicleType);
        return getAvailableSlots(floorId, vType, startTime, endTime);
    }

    public List<Integer> getAvailableSlots(Long floorId, VehicleType vehicleType,
            LocalDateTime startTime, LocalDateTime endTime) {
        
        Floor floor = floorRepository.findById(floorId)
                .orElseThrow(() -> new FloorNotFoundException("Floor not found with ID: " + floorId));

       
        int totalSlots = (vehicleType == VehicleType.TWO_WHEELER) ? floor.getTwoWheeler() : floor.getFourWheeler();

        
        List<Integer> occupiedSlots = reservationRepository.findOccupiedSlots(floorId, startTime, endTime);

        
        List<Integer> allSlots = IntStream.rangeClosed(1, totalSlots)
                .boxed()
                .collect(Collectors.toList());

        return allSlots.stream()
                .filter(slot -> !occupiedSlots.contains(slot))
                .collect(Collectors.toList());
    }

    private Integer findAvailableSlot(Long floorId, VehicleType vehicleType,
            LocalDateTime startTime, LocalDateTime endTime) {
        List<Integer> availableSlots = getAvailableSlots(floorId, vehicleType, startTime, endTime);
        return availableSlots.isEmpty() ? null : availableSlots.get(0);
    }

    @Override
    public List<ReservationDTO> getReservationsByVehicleNumber(String vehicleNumber) {
        List<Reservation> reservations = reservationRepository.findByVehicleNumber(vehicleNumber);
        return reservations.stream()
                .map(reservationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationDTO> getReservationsByCustomerName(String customerName) {
        List<Reservation> reservations = reservationRepository.findByCustomerName(customerName);
        return reservations.stream()
                .map(reservationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationDTO> getReservationsByPhoneNumber(String phoneNumber) {
        List<Reservation> reservations = reservationRepository.findByPhoneNumber(phoneNumber);
        return reservations.stream()
                .map(reservationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public boolean isSlotAvailable(Long floorId, Integer slotNumber,
            LocalDateTime startTime, LocalDateTime endTime) {
        List<Reservation> overlappingReservations = reservationRepository
                .findOverlappingReservations(floorId, slotNumber, startTime, endTime);
        return overlappingReservations.isEmpty();
    }

    private void validateReservationBusinessRules(ReservationDTO reservationDTO) {
        LocalDateTime startTime = reservationDTO.getStartTime();
        LocalDateTime endTime = reservationDTO.getEndTime();

       
        if (!startTime.isBefore(endTime)) {
            throw new RuntimeException("Start time must be before end time");
        }

       
        if (startTime.isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Start time cannot be in the past");
        }

       
        long hours = java.time.Duration.between(startTime, endTime).toHours();
        if (hours > 24) {
            throw new RuntimeException("Reservation duration cannot exceed 24 hours");
        }

       
        Floor floor = floorRepository.findById(reservationDTO.getFloorId())
                .orElseThrow(
                        () -> new FloorNotFoundException("Floor not found with ID: " + reservationDTO.getFloorId()));

       
        int maxSlots = (reservationDTO.getVehicleType() == VehicleType.TWO_WHEELER) ? floor.getTwoWheeler()
                : floor.getFourWheeler();

        if (reservationDTO.getSlotNumber() != null && reservationDTO.getSlotNumber() > maxSlots) {
            throw new RuntimeException("Invalid slot number. Max slots for " +
                    reservationDTO.getVehicleType() + " on this floor: " + maxSlots);
        }
    }

    private void validateNoDuplicateReservation(ReservationDTO reservationDTO) {
        String vehicleNumber = reservationDTO.getVehicleNumber();
        LocalDateTime startTime = reservationDTO.getStartTime();
        LocalDateTime endTime = reservationDTO.getEndTime();

        
        List<Reservation> exactDuplicates = reservationRepository.findExactDuplicateReservations(
                vehicleNumber, startTime, endTime);

        if (!exactDuplicates.isEmpty()) {
            throw new DuplicateReservationException(
                    "Duplicate reservation found! Vehicle " + vehicleNumber +
                            " already has a reservation for the exact same time period: " +
                            startTime + " to " + endTime);
        }

       
        List<Reservation> overlappingReservations = reservationRepository.findOverlappingReservationsByVehicle(
                vehicleNumber, startTime, endTime);

        if (!overlappingReservations.isEmpty()) {
            Reservation existingReservation = overlappingReservations.get(0);
            throw new DuplicateReservationException(
                    "Vehicle " + vehicleNumber + " already has an overlapping reservation from " +
                            existingReservation.getStartTime() + " to " + existingReservation.getEndTime() +
                            ". Cannot create overlapping reservations for the same vehicle.");
        }
    }
}