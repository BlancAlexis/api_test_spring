package fr.ablanc.vehicle_maintenance_api.service;

import fr.ablanc.vehicle_maintenance_api.model.MaintenancesEntity;
import fr.ablanc.vehicle_maintenance_api.model.VehiclesEntity;
import fr.ablanc.vehicle_maintenance_api.repository.MaintenancesRepository;
import fr.ablanc.vehicle_maintenance_api.repository.VehiclesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

//Service = UseCase Android
public interface MaintenanceService{

    public abstract List<MaintenancesEntity> getMaintenancesByVehicle(Long vehicleId);

    public abstract MaintenancesEntity createMaintenance(Long vehicleId, MaintenancesEntity maintenance);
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
    public List<MaintenancesEntity> getMaintenancesByVehicle(Long vehicleId) {
        if (!vehicleRepository.existsById(vehicleId)) {
            //throw new VehicleNotFoundException(vehicleId);
        }
        return maintenancesRepository.findByVehicleId(vehicleId);
    }

    @Override
    public MaintenancesEntity createMaintenance(Long vehicleId, MaintenancesEntity maintenance) {

        VehiclesEntity vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        maintenance.setVehicle(vehicle);

        return maintenancesRepository.save(maintenance);
    }
}