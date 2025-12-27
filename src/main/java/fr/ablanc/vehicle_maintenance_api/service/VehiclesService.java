package fr.ablanc.vehicle_maintenance_api.service;

import fr.ablanc.vehicle_maintenance_api.model.MaintenanceEntity;
import fr.ablanc.vehicle_maintenance_api.model.VehicleEntity;
import fr.ablanc.vehicle_maintenance_api.repository.VehiclesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

public interface VehiclesService {
    public abstract List<VehicleEntity> getVehicles();

    public abstract VehicleEntity createVehicle(VehicleEntity vehicle);

}
@Service
class VehiclesServiceImpl implements VehiclesService {

    private final VehiclesRepository vehiclesRepository;

    VehiclesServiceImpl(VehiclesRepository vehiclesRepository) {
        this.vehiclesRepository = vehiclesRepository;
    }
    @Override
    public List<VehicleEntity> getVehicles() {
        return vehiclesRepository.findAll();
    }

    @Override
    public VehicleEntity createVehicle(VehicleEntity vehicle) {
        return vehiclesRepository.save(vehicle);
    }
}
