package com.ecotracker.ecotracer_backend.controller;


import com.ecotracker.ecotracer_backend.dto.ActivityInput;
import com.ecotracker.ecotracer_backend.dto.CarbonResponse;
import com.ecotracker.ecotracer_backend.model.ActivityRecord;
import com.ecotracker.ecotracer_backend.service.CarbonCalculatorService;
import com.ecotracker.ecotracer_backend.repository.ActivityRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carbon")
@CrossOrigin(origins = "http://localhost:3000")
public class CarbonController {

    @Autowired
    private CarbonCalculatorService calculatorService;

    @Autowired
    private ActivityRecordRepository repository;

    @PostMapping("/calculate")
    public CarbonResponse calculateCarbon(@RequestBody ActivityInput input) {
        double footprint = calculatorService.calculateCarbonFootprint(input);
        String recommendation = calculatorService.generateRecommendation(input);

        // Save record to DB
        repository.save(new ActivityRecord(
                input.getDate(),
                input.getTransportation(),
                input.getTransportDistanceKm(),
                input.getEnergyConsumptionKwh(),
                input.getFoodType(),
                input.getFoodAmountKg(),
                footprint
        ));

        return new CarbonResponse(footprint, recommendation);
    }

    // New endpoint to fetch all saved activity records
    @GetMapping("/history")
    public List<ActivityRecord> getActivityHistory() {
        return repository.findAll();
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "EcoTracker API is running! 🌱";
    }
}

