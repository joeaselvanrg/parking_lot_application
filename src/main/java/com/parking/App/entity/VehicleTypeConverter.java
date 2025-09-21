package com.parking.App.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class VehicleTypeConverter implements AttributeConverter<VehicleType, Integer> {

    @Override
    public Integer convertToDatabaseColumn(VehicleType vehicleType) {
        if (vehicleType == null) {
            return null;
        }
        return vehicleType.getWheels(); // Returns 2 or 4
    }

    @Override
    public VehicleType convertToEntityAttribute(Integer wheels) {
        if (wheels == null) {
            return null;
        }
        return VehicleType.fromWheels(wheels);
    }
}