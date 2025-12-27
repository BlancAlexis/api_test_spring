package fr.ablanc.vehicle_maintenance_api.repository;

import fr.ablanc.vehicle_maintenance_api.model.VehiclesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiclesRepository extends JpaRepository<VehiclesEntity,Long> {

}

