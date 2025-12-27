package fr.ablanc.vehicle_maintenance_api.repository;

import fr.ablanc.vehicle_maintenance_api.model.MaintenancesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenancesRepository extends JpaRepository<MaintenancesEntity,Long> {
    List<MaintenancesEntity> findByVehicleId(Long vehicleId);

}
