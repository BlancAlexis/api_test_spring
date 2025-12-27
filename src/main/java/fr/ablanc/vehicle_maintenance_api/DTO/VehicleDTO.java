package fr.ablanc.vehicle_maintenance_api.DTO;

import java.math.BigDecimal;

public record VehicleDTO(
        Long id,
        String brand,
        String model,
        int year,
        BigDecimal mileage
) {}
