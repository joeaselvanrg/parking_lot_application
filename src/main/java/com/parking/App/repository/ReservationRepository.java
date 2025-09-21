package com.parking.App.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.parking.App.entity.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Find overlapping reservations for a specific floor and slot
    @Query("SELECT r FROM Reservation r WHERE r.floor.id = :floorId AND r.slotNumber = :slotNumber AND " +
            "((r.startTime < :endTime) AND (r.endTime > :startTime))")
    List<Reservation> findOverlappingReservations(
            @Param("floorId") Long floorId,
            @Param("slotNumber") Integer slotNumber,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

    // Find all reservations for a specific floor
    List<Reservation> findByFloorId(Long floorId);

    // Find reservations by vehicle number
    List<Reservation> findByVehicleNumber(String vehicleNumber);

    // Find reservations by customer name
    List<Reservation> findByCustomerName(String customerName);

    // Find reservations by phone number
    List<Reservation> findByPhoneNumber(String phoneNumber);

    // Find overlapping reservations for a specific vehicle (to prevent duplicates)
    @Query("SELECT r FROM Reservation r WHERE r.vehicleNumber = :vehicleNumber AND " +
            "((r.startTime < :endTime) AND (r.endTime > :startTime))")
    List<Reservation> findOverlappingReservationsByVehicle(
            @Param("vehicleNumber") String vehicleNumber,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

    // Find exact duplicate reservations (same vehicle, same time)
    @Query("SELECT r FROM Reservation r WHERE r.vehicleNumber = :vehicleNumber AND " +
            "r.startTime = :startTime AND r.endTime = :endTime")
    List<Reservation> findExactDuplicateReservations(
            @Param("vehicleNumber") String vehicleNumber,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

    // Find available slots for a given floor and time range
    @Query("SELECT DISTINCT r.slotNumber FROM Reservation r WHERE r.floor.id = :floorId AND " +
            "((r.startTime < :endTime) AND (r.endTime > :startTime))")
    List<Integer> findOccupiedSlots(
            @Param("floorId") Long floorId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);

    // Find reservations within a date range
    @Query("SELECT r FROM Reservation r WHERE r.startTime >= :startTime AND r.endTime <= :endTime")
    List<Reservation> findReservationsInDateRange(
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);
}