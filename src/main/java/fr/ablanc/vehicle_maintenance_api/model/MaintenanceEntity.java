package fr.ablanc.vehicle_maintenance_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

@Entity
@Table(name = "maintenance")
public class MaintenanceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private BigDecimal mileage;
    private LocalDate date;
    private BigDecimal price;
    @Column(name = "maintenance_type")
    @Enumerated(EnumType.STRING)
    private MaintenanceType maintenanceType;
    @ManyToOne(fetch = FetchType.LAZY)
    private VehicleEntity vehicule;

    public MaintenanceEntity(Long id, VehicleEntity vehicule, BigDecimal price, MaintenanceType maintenanceType, LocalDate date, BigDecimal mileage, String description) {
        this.id = id;
        this.vehicule = vehicule;
        this.price = price;
        this.maintenanceType = maintenanceType;
        this.date = date;
        this.mileage = mileage;
        this.description = description;
    }

    public MaintenanceEntity() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getMileage() {
        return mileage;
    }

    public void setMileage(BigDecimal mileage) {
        this.mileage = mileage;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public MaintenanceType getMaintenanceType() {
        return maintenanceType;
    }

    public void setMaintenanceType(MaintenanceType maintenanceType) {
        this.maintenanceType = maintenanceType;
    }

    public VehicleEntity getVehicule() {
        return vehicule;
    }

    public void setVehicle(VehicleEntity vehicule) {
        this.vehicule = vehicule;
    }
}

