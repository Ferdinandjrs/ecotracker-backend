package com.ecotracker.ecotracer_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "activity_records")
public class ActivityRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String date;
    private String transportation;
    private double transportDistanceKm;
    private double energyConsumptionKwh;
    private String foodType;
    private double foodAmountKg;
    private double carbonFootprint;

    public ActivityRecord() {
    }

    public ActivityRecord(String date, String transportation, double transportDistanceKm,
                          double energyConsumptionKwh, String foodType, double foodAmountKg,
                          double carbonFootprint) {
        this.date = date;
        this.transportation = transportation;
        this.transportDistanceKm = transportDistanceKm;
        this.energyConsumptionKwh = energyConsumptionKwh;
        this.foodType = foodType;
        this.foodAmountKg = foodAmountKg;
        this.carbonFootprint = carbonFootprint;
    }

    // Getters and setters for all fields
    public Long getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTransportation() {
        return transportation;
    }

    public void setTransportation(String transportation) {
        this.transportation = transportation;
    }

    public double getTransportDistanceKm() {
        return transportDistanceKm;
    }

    public void setTransportDistanceKm(double transportDistanceKm) {
        this.transportDistanceKm = transportDistanceKm;
    }

    public double getEnergyConsumptionKwh() {
        return energyConsumptionKwh;
    }

    public void setEnergyConsumptionKwh(double energyConsumptionKwh) {
        this.energyConsumptionKwh = energyConsumptionKwh;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public double getFoodAmountKg() {
        return foodAmountKg;
    }

    public void setFoodAmountKg(double foodAmountKg) {
        this.foodAmountKg = foodAmountKg;
    }

    public double getCarbonFootprint() {
        return carbonFootprint;
    }

    public void setCarbonFootprint(double carbonFootprint) {
        this.carbonFootprint = carbonFootprint;
    }
}

