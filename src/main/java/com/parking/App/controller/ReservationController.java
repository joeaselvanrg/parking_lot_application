package com.parking.App.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.parking.App.dto.ReservationDTO;
import com.parking.App.service.ReservationService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api")
@Validated
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    /**
     * POST /reserve – Reserve a slot for a given time range
     */
    @PostMapping("/reserve")
    public ResponseEntity<?> reserveSlot(@Valid @RequestBody ReservationDTO reservationDTO) {
        try {
            ReservationDTO createdReservation = reservationService.reserveSlot(reservationDTO);
            return new ResponseEntity<>(createdReservation, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * GET /availability – List available slots for a given time range
     */
    @GetMapping("/availability")
    public ResponseEntity<?> getAvailableSlots(
            @RequestParam @NotNull Long floorId,
            @RequestParam @NotNull Integer vehicleType,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        try {
            List<Integer> availableSlots = reservationService.getAvailableSlots(floorId, vehicleType, startTime,
                    endTime);
            return new ResponseEntity<>(availableSlots, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * GET /reservations/{id} – Fetch reservation details
     */
    @GetMapping("/reservations/{id}")
    public ResponseEntity<?> getReservationById(@PathVariable Long id) {
        try {
            ReservationDTO reservation = reservationService.getReservationById(id);
            return new ResponseEntity<>(reservation, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * DELETE /reservations/{id} – Cancel a reservation
     */
    @DeleteMapping("/reservations/{id}")
    public ResponseEntity<String> cancelReservation(@PathVariable Long id) {
        try {
            reservationService.cancelReservation(id);
            return new ResponseEntity<>("Reservation cancelled successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to cancel reservation: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * GET /reservations – Get all reservations
     */
    @GetMapping("/reservations")
    public ResponseEntity<?> getAllReservations() {
        try {
            List<ReservationDTO> reservations = reservationService.getAllReservations();
            return new ResponseEntity<>(reservations, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * GET /reservations/vehicle/{vehicleNumber} – Get reservations by vehicle
     * number
     */
    @GetMapping("/reservations/vehicle/{vehicleNumber}")
    public ResponseEntity<?> getReservationsByVehicleNumber(@PathVariable String vehicleNumber) {
        try {
            List<ReservationDTO> reservations = reservationService.getReservationsByVehicleNumber(vehicleNumber);
            return new ResponseEntity<>(reservations, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * GET /reservations/customer/{customerName} – Get reservations by customer name
     */
    @GetMapping("/reservations/customer/{customerName}")
    public ResponseEntity<?> getReservationsByCustomerName(@PathVariable String customerName) {
        try {
            List<ReservationDTO> reservations = reservationService.getReservationsByCustomerName(customerName);
            return new ResponseEntity<>(reservations, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * GET /reservations/phone/{phoneNumber} – Get reservations by phone number
     */
    @GetMapping("/reservations/phone/{phoneNumber}")
    public ResponseEntity<?> getReservationsByPhoneNumber(@PathVariable String phoneNumber) {
        try {
            List<ReservationDTO> reservations = reservationService.getReservationsByPhoneNumber(phoneNumber);
            return new ResponseEntity<>(reservations, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * GET /slots/check-availability – Check if a specific slot is available
     */
    @GetMapping("/slots/check-availability")
    public ResponseEntity<Boolean> checkSlotAvailability(
            @RequestParam @NotNull Long floorId,
            @RequestParam @NotNull Integer slotNumber,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        try {
            boolean isAvailable = reservationService.isSlotAvailable(floorId, slotNumber, startTime, endTime);
            return new ResponseEntity<>(isAvailable, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);
        }
    }
}