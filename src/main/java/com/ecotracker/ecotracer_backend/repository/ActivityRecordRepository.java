package com.ecotracker.ecotracer_backend.repository;

import com.ecotracker.ecotracer_backend.model.ActivityRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ActivityRecordRepository extends JpaRepository<ActivityRecord, Long> {
    // You can add custom queries here if needed
}