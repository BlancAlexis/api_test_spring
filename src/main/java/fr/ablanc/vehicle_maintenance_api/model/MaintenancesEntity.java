package fr.ablanc.vehicle_maintenance_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
@Table(name = "maintenances")
public class MaintenancesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    @Column(nullable = false)
    private BigDecimal mileage;
    @Column(nullable = false)
    private LocalDate date;
    @Column(nullable = false)
    private BigDecimal price;
    @Column(name = "maintenance_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private MaintenanceType maintenanceType;
    @ManyToOne(fetch = FetchType.LAZY)
    private VehiclesEntity vehicle;

    // -------------------
    // Constructeurs JPA
    // -------------------
    public MaintenancesEntity() {}

    public MaintenancesEntity(VehiclesEntity vehicle, BigDecimal price, MaintenanceType maintenanceType, LocalDate date, BigDecimal mileage, String description) {
        this.vehicle = vehicle;
        this.price = price;
        this.maintenanceType = maintenanceType;
        this.date = date;
        this.mileage = mileage;
        this.description = description;
    }
    public Long getId() {
        return id;
    }

    protected void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    protected void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getMileage() {
        return mileage;
    }

    protected void setMileage(BigDecimal mileage) {
        this.mileage = mileage;
    }

    public LocalDate getDate() {
        return date;
    }

    protected void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getPrice() {
        return price;
    }

    protected void setPrice(BigDecimal price) {
        this.price = price;
    }

    public MaintenanceType getMaintenanceType() {
        return maintenanceType;
    }

    protected void setMaintenanceType(MaintenanceType maintenanceType) {
        this.maintenanceType = maintenanceType;
    }

    public VehiclesEntity getVehicle() {
        return vehicle;
    }

    public void setVehicle(VehiclesEntity vehicle) {
        this.vehicle = vehicle;
    }


    public static class Builder {
        private String description;
        private BigDecimal mileage;
        private LocalDate date;
        private BigDecimal price;
        private MaintenanceType maintenanceType;
        private VehiclesEntity vehicle;


        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder mileage(BigDecimal mileage) {
            this.mileage = mileage;
            return this;
        }

        public Builder date(LocalDate date) {
            this.date = date;
            return this;
        }

        public Builder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public Builder maintenanceType(MaintenanceType maintenanceType) {
            this.maintenanceType = maintenanceType;
            return this;
        }

        public Builder vehicle(VehiclesEntity vehicle) {
            this.vehicle = vehicle;
            return this;
        }

        public MaintenancesEntity build() {
            return new MaintenancesEntity( vehicle, price, maintenanceType, date, mileage, description);
        }
    }
}