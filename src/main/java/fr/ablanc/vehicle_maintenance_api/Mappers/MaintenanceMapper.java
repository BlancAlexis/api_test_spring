package fr.ablanc.vehicle_maintenance_api.Mappers;

import fr.ablanc.vehicle_maintenance_api.DTO.MaintenanceDTO;
import fr.ablanc.vehicle_maintenance_api.model.MaintenanceEntity;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceMapper {
    public MaintenanceDTO toMaintenanceDTO(MaintenanceEntity maintenanceEntity) {
        MaintenanceDTO maintenanceDTO = new MaintenanceDTO(
                maintenanceEntity.getId(),
                maintenanceEntity.getDescription(),
                maintenanceEntity.getMileage(),
                maintenanceEntity.getDate(),
                maintenanceEntity.getPrice(),
                maintenanceEntity.getMaintenanceType()
        );
        return maintenanceDTO;
    }

    public MaintenanceEntity toMaintenanceEntity(MaintenanceDTO dto) {
        MaintenanceEntity entity = new MaintenanceEntity();
        entity.setDescription(dto.description());
        entity.setMileage(dto.mileage());
        entity.setDate(dto.date());
        entity.setPrice(dto.price());
        entity.setMaintenanceType(dto.maintenanceType());
        return entity;
    }

}