package fr.ablanc.vehicle_maintenance_api.Mappers;


import fr.ablanc.vehicle_maintenance_api.DTO.VehicleDTO;
import fr.ablanc.vehicle_maintenance_api.model.VehiclesEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class VehicleMapper {
    public VehicleDTO toVehicleDTO(VehiclesEntity vehiclesEntity) {
        VehicleDTO vehicleDTO = new VehicleDTO(
                vehiclesEntity.getId(),
                vehiclesEntity.getBrand(),
                vehiclesEntity.getModel(),
                vehiclesEntity.getYearMonth().getYear(),
                vehiclesEntity.getMileage()
        );
        return vehicleDTO;
    }

    public VehiclesEntity toVehicleEntity(VehicleDTO dto){
        return new  VehiclesEntity.Builder()
       .brand(dto.brand())
       .model(dto.model())
       .yearMonth(LocalDate.of(dto.year(), 1, 1))
       .mileage(dto.mileage())
                 .build();

    }

}



