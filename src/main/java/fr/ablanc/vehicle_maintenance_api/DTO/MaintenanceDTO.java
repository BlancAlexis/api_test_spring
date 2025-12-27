package fr.ablanc.vehicle_maintenance_api.DTO;

import fr.ablanc.vehicle_maintenance_api.model.MaintenanceType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MaintenanceDTO(
        String description,
        BigDecimal mileage,
        LocalDate date,
        BigDecimal price,
        MaintenanceType maintenanceType,
        Long vehicleId

) {
}