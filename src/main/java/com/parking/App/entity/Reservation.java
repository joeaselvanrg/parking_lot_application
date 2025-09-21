package com.parking.App.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Customer name is mandatory")
    private String customerName;

    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Vehicle number is mandatory")
    @Pattern(regexp = "^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$", message = "Vehicle number must match format XX00XX0000 (e.g., KA05MH1234)")
    private String vehicleNumber;

    @NotNull(message = "Floor is mandatory")
    @ManyToOne
    @JoinColumn(name = "floor_id", referencedColumnName = "id")
    private Floor floor;

    @NotNull(message = "Vehicle type is mandatory")
    @Convert(converter = VehicleTypeConverter.class)
    private VehicleType vehicleType;

    @NotNull(message = "Start time is mandatory")
    private LocalDateTime startTime;

    @NotNull(message = "End time is mandatory")
    private LocalDateTime endTime;

    @DecimalMin(value = "0.0", message = "Cost must be non-negative")
    private Double cost;

    // Auto-assigned slot number
    @Min(value = 1, message = "Slot number must be positive")
    private Integer slotNumber;

    // Custom validation method to check business rules
    public boolean isValidReservation() {
        if (startTime == null || endTime == null) {
            return false;
        }

        // Start time must be before end time
        if (!startTime.isBefore(endTime)) {
            return false;
        }

        // Start time should not be in the past
        if (startTime.isBefore(LocalDateTime.now())) {
            return false;
        }

        // Reservation duration cannot exceed 24 hours
        long hours = java.time.Duration.between(startTime, endTime).toHours();
        if (hours > 24) {
            return false;
        }

        return true;
    }

    // Calculate duration in hours (rounded up for partial hours)
    public long getDurationInHours() {
        if (startTime == null || endTime == null) {
            return 0;
        }

        long minutes = java.time.Duration.between(startTime, endTime).toMinutes();
        return (long) Math.ceil(minutes / 60.0);
    }

    // Calculate cost based on vehicle type and duration
    public void calculateCost() {
        if (vehicleType != null) {
            long hours = getDurationInHours();
            this.cost = hours * vehicleType.getHourlyRate();
        }
    }
}