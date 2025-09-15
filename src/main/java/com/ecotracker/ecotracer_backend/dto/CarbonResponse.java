package com.ecotracker.ecotracer_backend.dto;

public class CarbonResponse {
    private double carbonFootprint;
    private String recommendation;
    public CarbonResponse() {
    }
    public CarbonResponse(double carbonFootprint, String recommendation) {
        this.carbonFootprint = carbonFootprint;
        this.recommendation = recommendation;
    }
    public double getCarbonFootprint() {
        return carbonFootprint;
    }
    public void setCarbonFootprint(double carbonFootprint) {
        this.carbonFootprint = carbonFootprint;
    }
    public String getRecommendation() {
        return recommendation;
    }
    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }
}
