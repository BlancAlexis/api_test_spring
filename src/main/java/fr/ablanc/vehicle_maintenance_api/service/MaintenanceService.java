package fr.ablanc.vehicle_maintenance_api.service;

import fr.ablanc.vehicle_maintenance_api.model.MaintenanceEntity;
import fr.ablanc.vehicle_maintenance_api.model.VehicleEntity;
import fr.ablanc.vehicle_maintenance_api.repository.MaintenancesRepository;
import fr.ablanc.vehicle_maintenance_api.repository.VehiclesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

//Service = UseCase Android
public interface MaintenanceService{

    public abstract List<MaintenanceEntity> getMaintenancesByVehicle(Long vehicleId);

    public abstract MaintenanceEntity createMaintenance(Long vehicleId, MaintenanceEntity maintenance);
}
@Service
class MaintenanceServiceImpl implements MaintenanceService{

    private final VehiclesRepository vehicleRepository;
    private final MaintenancesRepository maintenancesRepository;

    public MaintenanceServiceImpl(
            VehiclesRepository vehicleRepository,
            MaintenancesRepository maintenancesRepository
    ) {
        this.vehicleRepository = vehicleRepository;
        this.maintenancesRepository = maintenancesRepository;
    }

    @Override
    public List<MaintenanceEntity> getMaintenancesByVehicle(Long vehicleId) {
        // Optionnel mais propre : vérifier l'existence du véhicule
//        if (!vehicleRepository.existsById(vehicleId)) {
//            throw new VehicleNotFoundException(vehicleId);
//        }
        return maintenancesRepository.findByVehicleId(vehicleId);
    }

    @Override
    public MaintenanceEntity createMaintenance(Long vehicleId, MaintenanceEntity maintenance) {

        VehicleEntity vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        maintenance.setVehicle(vehicle);

        return maintenancesRepository.save(maintenance);
    }
}