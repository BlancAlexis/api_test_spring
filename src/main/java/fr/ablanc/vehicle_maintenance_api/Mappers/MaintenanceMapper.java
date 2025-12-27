package fr.ablanc.vehicle_maintenance_api.Mappers;

import fr.ablanc.vehicle_maintenance_api.DTO.MaintenanceDTO;
import fr.ablanc.vehicle_maintenance_api.model.MaintenancesEntity;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceMapper {
    public MaintenanceDTO toMaintenanceDTO(MaintenancesEntity maintenancesEntity) {
        MaintenanceDTO maintenanceDTO = new MaintenanceDTO(
                maintenancesEntity.getDescription(),
                maintenancesEntity.getMileage(),
                maintenancesEntity.getDate(),
                maintenancesEntity.getPrice(),
                maintenancesEntity.getMaintenanceType(),
                maintenancesEntity.getVehicle() != null ? maintenancesEntity.getVehicle().getId() : null

        );
        return maintenanceDTO;
    }

    public MaintenancesEntity toMaintenanceEntity(MaintenanceDTO dto) {
        return new MaintenancesEntity.Builder()
                .description(dto.description())
                .mileage(dto.mileage())
                .date(dto.date())
                .price(dto.price())
                .maintenanceType(dto.maintenanceType())
                .build();
    }

}