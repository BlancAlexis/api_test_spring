package fr.ablanc.vehicle_maintenance_api.Mappers;


import fr.ablanc.vehicle_maintenance_api.DTO.VehicleDTO;
import fr.ablanc.vehicle_maintenance_api.model.VehicleEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class VehicleMapper {
    public VehicleDTO toVehicleDTO(VehicleEntity vehicleEntity) {
        VehicleDTO vehicleDTO = new VehicleDTO(
                vehicleEntity.getId(),
                vehicleEntity.getBrand(),
                vehicleEntity.getModel(),
                vehicleEntity.getYearMonth().getYear(),
                vehicleEntity.getMileage()
        );
        return vehicleDTO;
    }

    public VehicleEntity toVehicleEntity(VehicleDTO dto){
        VehicleEntity entity = new VehicleEntity();
        entity.setBrand(dto.brand());
        entity.setModel(dto.model());
        entity.setYearMonth(LocalDate.ofEpochDay(dto.year()));
        entity.setMileage(dto.mileage());
        return entity;
    }

}



