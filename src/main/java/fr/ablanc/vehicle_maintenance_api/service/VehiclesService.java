package fr.ablanc.vehicle_maintenance_api.service;

import fr.ablanc.vehicle_maintenance_api.model.VehiclesEntity;
import fr.ablanc.vehicle_maintenance_api.repository.VehiclesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

public interface VehiclesService {
    public abstract List<VehiclesEntity> getVehicles();

    public abstract VehiclesEntity createVehicle(VehiclesEntity vehicle);

}
@Service
class VehiclesServiceImpl implements VehiclesService {

    private final VehiclesRepository vehiclesRepository;

    VehiclesServiceImpl(VehiclesRepository vehiclesRepository) {
        this.vehiclesRepository = vehiclesRepository;
    }
    @Override
    public List<VehiclesEntity> getVehicles() {
        return vehiclesRepository.findAll();
    }

    @Override
    public VehiclesEntity createVehicle(VehiclesEntity vehicle) {
        return vehiclesRepository.save(vehicle);
    }
}
