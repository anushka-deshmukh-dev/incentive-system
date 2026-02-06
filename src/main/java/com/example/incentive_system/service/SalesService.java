package com.example.incentive_system.service;

import com.example.incentive_system.model.SalesEntity;
import com.example.incentive_system.repository.SalesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SalesService {

    private final SalesRepository salesRepository;

    public Map<String, Integer> getSalesSummary(String employeeId) {
        return salesRepository.findByEmployeeId(employeeId)
                .stream()
                .collect(Collectors.groupingBy(
                        SalesEntity::getVehicleType,
                        Collectors.summingInt(SalesEntity::getQuantity)));
    }
}