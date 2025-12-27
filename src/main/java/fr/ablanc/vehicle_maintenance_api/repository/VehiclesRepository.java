package fr.ablanc.vehicle_maintenance_api.repository;

import fr.ablanc.vehicle_maintenance_api.model.MaintenanceEntity;
import fr.ablanc.vehicle_maintenance_api.model.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehiclesRepository extends JpaRepository<VehicleEntity,Long> {

}

