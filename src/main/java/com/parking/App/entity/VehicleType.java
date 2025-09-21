package com.parking.App.entity;

public enum VehicleType {
    TWO_WHEELER(2, 20.0),
    FOUR_WHEELER(4, 30.0);

    private final int wheels;
    private final double hourlyRate;

    VehicleType(int wheels, double hourlyRate) {
        this.wheels = wheels;
        this.hourlyRate = hourlyRate;
    }

    public int getWheels() {
        return wheels;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public static VehicleType fromWheels(int wheels) {
        for (VehicleType type : VehicleType.values()) {
            if (type.wheels == wheels) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid vehicle type: " + wheels + ". Must be 2 or 4.");
    }
}