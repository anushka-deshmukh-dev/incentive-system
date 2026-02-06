package com.example.incentive_system.repository;

import com.example.incentive_system.model.SalesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalesRepository extends JpaRepository<SalesEntity, Long> {
    List<SalesEntity> findByEmployeeId(String employeeId);
}