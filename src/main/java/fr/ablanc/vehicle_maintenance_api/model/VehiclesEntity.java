package fr.ablanc.vehicle_maintenance_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "vehicles")
public class VehiclesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String brand;
    @Column(nullable = false)
    private String model;
    private String description;
    @Column(nullable = false)
    private BigDecimal mileage;
    @Column(name = "year_month", nullable = false)
    private LocalDate yearMonth;


    public VehiclesEntity() {
    }

    public VehiclesEntity(String brand, String model, String description, BigDecimal mileage, LocalDate yearMonth) {
        this.brand = brand;
        this.model = model;
        this.description = description;
        this.mileage = mileage;
        this.yearMonth = yearMonth;
    }

    public Long getId() {
        return id;
    }

    protected void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    protected void setBrand(String brand) {
        this.brand = brand;
    }


    protected void setModel(String model) {
        this.model = model;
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

    public LocalDate getYearMonth() {
        return yearMonth;
    }

    protected void setYearMonth(LocalDate yearMonth) {
        this.yearMonth = yearMonth;
    }

    public static class Builder {
        private String brand;
        private String model;
        private String description;
        private BigDecimal mileage;
        private LocalDate yearMonth;


        public Builder brand(String brand) {
            this.brand = brand;
            return this;
        }
        public Builder model(String model) {
            this.model = model;
            return this;
        }
        public Builder description(String description) {
            this.description = description;
            return this;
        }
        public Builder mileage(BigDecimal mileage) {
            this.mileage = mileage;
            return this;
        }
        public Builder yearMonth(LocalDate yearMonth) {
            this.yearMonth = yearMonth;
            return this;
        }
        public VehiclesEntity build() {
            return new VehiclesEntity(brand, model, description, mileage, yearMonth);
        }
    }
}