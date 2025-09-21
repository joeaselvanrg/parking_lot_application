package com.parking.App.dto;

import java.time.LocalDateTime;

import com.parking.App.entity.VehicleType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ReservationDTO {

    private Long id;

    @NotBlank(message = "Customer name is mandatory")
    private String customerName;

    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Vehicle number is mandatory")
    @Pattern(regexp = "^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$", message = "Vehicle number must match format XX00XX0000 (e.g., KA05MH1234)")
    private String vehicleNumber;

    @NotNull(message = "Floor ID is mandatory")
    private Long floorId;

    @NotNull(message = "Vehicle type is mandatory")
    private VehicleType vehicleType;

    @NotNull(message = "Start time is mandatory")
    private LocalDateTime startTime;

    @NotNull(message = "End time is mandatory")
    private LocalDateTime endTime;

    @DecimalMin(value = "0.0", message = "Cost must be non-negative")
    private Double cost;

    // Auto-assigned, no need to send in request
    private Integer slotNumber;

    // Additional fields for response
    private Integer floorNo; // For display purposes
    private Long durationInHours; // Calculated duration
}