package fr.ablanc.vehicle_maintenance_api.Controller;

import fr.ablanc.vehicle_maintenance_api.DTO.MaintenanceDTO;
import fr.ablanc.vehicle_maintenance_api.DTO.VehicleDTO;
import fr.ablanc.vehicle_maintenance_api.Mappers.MaintenanceMapper;
import fr.ablanc.vehicle_maintenance_api.Mappers.VehicleMapper;
import fr.ablanc.vehicle_maintenance_api.model.MaintenanceEntity;
import fr.ablanc.vehicle_maintenance_api.model.MaintenanceType;
import fr.ablanc.vehicle_maintenance_api.model.VehicleEntity;
import fr.ablanc.vehicle_maintenance_api.repository.VehiclesRepository;
import fr.ablanc.vehicle_maintenance_api.service.MaintenanceService;
import fr.ablanc.vehicle_maintenance_api.service.VehiclesService;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/")
public class VehiclesController {

    private final VehiclesService vehiclesService;
    private final MaintenanceService maintenanceService;
    private final VehicleMapper vehicleMapper;
    private final MaintenanceMapper maintenanceMapper;



    public VehiclesController(VehiclesService vehiclesService, MaintenanceService maintenanceService, VehicleMapper vehicleMapper, MaintenanceMapper maintenanceMapper) {
        this.vehiclesService = vehiclesService;
        this.maintenanceService = maintenanceService;
        this.vehicleMapper = vehicleMapper;
        this.maintenanceMapper = maintenanceMapper;
    }

    @GetMapping("vehicles")
    public List<VehicleDTO> getVehicles(){
       return vehiclesService.getVehicles().stream().map(vehicleMapper::toVehicleDTO).toList();
    }
    @GetMapping("vehicles/{id}/maintenances")
    public List<MaintenanceDTO> getMaintenancesByVehicle(@PathVariable Long id){

        return maintenanceService.getMaintenancesByVehicle(id).stream().map(maintenanceMapper::toMaintenanceDTO).toList();
    }
    @PostMapping("/vehicles")
    public VehicleDTO createVehicle(@RequestBody VehicleDTO vehicleDTO) {
        VehicleEntity entity = vehicleMapper.toVehicleEntity(vehicleDTO); // On converti ce qu peut l'être
        VehicleEntity saved = vehiclesService.createVehicle(entity);
        return vehicleMapper.toVehicleDTO(saved);
    }
    @PostMapping("vehicules/{id}/maintenances")
    public boolean addMaintenance(@PathVariable Long id, @RequestBody MaintenanceDTO maintenanceDTO){
        maintenanceService.createMaintenance(id, maintenanceMapper.toMaintenanceEntity(maintenanceDTO));
        return true;
    }
}

