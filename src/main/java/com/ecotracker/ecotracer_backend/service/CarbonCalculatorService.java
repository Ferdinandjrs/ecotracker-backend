package com.ecotracker.ecotracer_backend.service;

import com.ecotracker.ecotracer_backend.dto.ActivityInput;
import com.ecotracker.ecotracer_backend.model.ActivityRecord;
import com.ecotracker.ecotracer_backend.repository.ActivityRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CarbonCalculatorService {

    @Autowired
    private ActivityRecordRepository repository;

    // Emission factors (same as before)
    private static final double CAR_EMISSION_PER_KM = 0.21;
    private static final double BUS_EMISSION_PER_KM = 0.05;
    private static final double BIKE_EMISSION_PER_KM = 0.0;
    private static final double ELECTRICITY_EMISSION_PER_KWH = 0.5;
    private static final double MEAT_EMISSION_PER_KG = 27.0;
    private static final double VEGETABLE_EMISSION_PER_KG = 2.0;

    public double calculateCarbonFootprint(ActivityInput input) {
        double transportEmission = 0.0;
        switch (input.getTransportation().toLowerCase()) {
            case "car":
                transportEmission = input.getTransportDistanceKm() * CAR_EMISSION_PER_KM;
                break;
            case "bus":
                transportEmission = input.getTransportDistanceKm() * BUS_EMISSION_PER_KM;
                break;
            case "bike":
                transportEmission = input.getTransportDistanceKm() * BIKE_EMISSION_PER_KM;
                break;
            default:
                transportEmission = 0.0;
        }

        double energyEmission = input.getEnergyConsumptionKwh() * ELECTRICITY_EMISSION_PER_KWH;

        double foodEmission = 0.0;
        switch (input.getFoodType().toLowerCase()) {
            case "meat":
                foodEmission = input.getFoodAmountKg() * MEAT_EMISSION_PER_KG;
                break;
            case "vegetables":
                foodEmission = input.getFoodAmountKg() * VEGETABLE_EMISSION_PER_KG;
                break;
            default:
                foodEmission = 0.0;
        }

        return transportEmission + energyEmission + foodEmission;
    }

    public String generateRecommendation(ActivityInput input) {
        if ("car".equalsIgnoreCase(input.getTransportation())) {
            return "Use public transportation today → save " + (input.getTransportDistanceKm() * (CAR_EMISSION_PER_KM - BUS_EMISSION_PER_KM)) + " kg of CO2";
        }
        return "Keep up the good work!";
    }

    // New method to save record
    public ActivityRecord saveActivityRecord(ActivityInput input, double carbonFootprint) {
        ActivityRecord record = new ActivityRecord(
                input.getDate(),
                input.getTransportation(),
                input.getTransportDistanceKm(),
                input.getEnergyConsumptionKwh(),
                input.getFoodType(),
                input.getFoodAmountKg(),
                carbonFootprint
        );
        return repository.save(record);
    }
}
