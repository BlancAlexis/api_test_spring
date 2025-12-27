package fr.ablanc.vehicle_maintenance_api.Controller;

import fr.ablanc.vehicle_maintenance_api.DTO.MaintenanceDTO;
import fr.ablanc.vehicle_maintenance_api.DTO.VehicleDTO;
import fr.ablanc.vehicle_maintenance_api.Mappers.MaintenanceMapper;
import fr.ablanc.vehicle_maintenance_api.Mappers.VehicleMapper;
import fr.ablanc.vehicle_maintenance_api.model.MaintenancesEntity;
import fr.ablanc.vehicle_maintenance_api.model.VehiclesEntity;
import fr.ablanc.vehicle_maintenance_api.service.MaintenanceService;
import fr.ablanc.vehicle_maintenance_api.service.VehiclesService;
import org.springframework.web.bind.annotation.*;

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
        VehiclesEntity entity = vehicleMapper.toVehicleEntity(vehicleDTO); // On converti ce qu peut l'être
        VehiclesEntity saved = vehiclesService.createVehicle(entity);
        return vehicleMapper.toVehicleDTO(saved);
    }
    @PostMapping("vehicles/{id}/maintenances")
    public MaintenanceDTO addMaintenance(@PathVariable Long id, @RequestBody MaintenanceDTO maintenanceDTO){
        MaintenancesEntity saved = maintenanceService.createMaintenance(id, maintenanceMapper.toMaintenanceEntity(maintenanceDTO)
        );
        return maintenanceMapper.toMaintenanceDTO(saved);
    }
}

