package com.example.incentive_system.service;

import com.example.incentive_system.dto.*;
import com.example.incentive_system.model.IncentiveResultEntity;
import com.example.incentive_system.repository.IncentiveResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class IncentiveCalculationService {

    private final SalesService salesService;
    private final RuleEngineService ruleEngineService;
    private final IncentiveResultRepository resultRepository;

    public IncentiveResponseDTO calculate(String employeeId, String role) {

        Map<String, Integer> salesSummary = salesService.getSalesSummary(employeeId);

        List<RuleResultDTO> ruleResults = ruleEngineService.applyStructuredRules(role, salesSummary);

        BigDecimal total = ruleResults.stream()
                .map(RuleResultDTO::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        IncentiveResultEntity entity = new IncentiveResultEntity();
        entity.setEmployeeId(employeeId);
        entity.setTotalIncentive(total);
        entity.setStatus("SUCCESS");
        entity.setCalculationDate(LocalDate.now());

        resultRepository.save(entity);

        return new IncentiveResponseDTO(employeeId, total, "SUCCESS");
    }
}