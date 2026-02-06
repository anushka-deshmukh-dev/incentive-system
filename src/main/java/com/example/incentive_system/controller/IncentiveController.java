package com.example.incentive_system.controller;

import com.example.incentive_system.dto.IncentiveResponseDTO;
import com.example.incentive_system.service.IncentiveCalculationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/incentives")
@RequiredArgsConstructor
public class IncentiveController {

    private final IncentiveCalculationService calculationService;

    @PostMapping("/calculate")
    public IncentiveResponseDTO calculate(
            @RequestParam String employeeId,
            @RequestParam String role) {

        return calculationService.calculate(employeeId, role);
    }
}