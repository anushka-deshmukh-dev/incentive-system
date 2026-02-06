package com.example.incentive_system.repository;

import com.example.incentive_system.model.IncentiveResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncentiveResultRepository
        extends JpaRepository<IncentiveResultEntity, Long> {
}