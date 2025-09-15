package com.ecotracker.ecotracer_backend.dto;

public class ActivityInput {
    private String date;
    private String transportation;
    private double transportDistanceKm;
    private double energyConsumptionKwh;
    private String foodType;
    private double foodAmountKg;
    // Constructors
    public ActivityInput() {
    }
    public ActivityInput(String date, String transportation, double transportDistanceKm,
                         double energyConsumptionKwh, String foodType, double foodAmountKg) {
        this.date = date;
        this.transportation = transportation;
        this.transportDistanceKm = transportDistanceKm;
        this.energyConsumptionKwh = energyConsumptionKwh;
        this.foodType = foodType;
        this.foodAmountKg = foodAmountKg;
    }

    // Getters and Setters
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
}
