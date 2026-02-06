package com.example.incentive_system.service;

import com.example.incentive_system.dto.RuleResultDTO;
import com.example.incentive_system.model.RuleEntity;
import com.example.incentive_system.repository.RuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
public class RuleEngineService {

    private final RuleRepository ruleRepository;

    public List<RuleResultDTO> applyStructuredRules(
            String role,
            Map<String, Integer> vehicleSales) {

        List<RuleEntity> rules = ruleRepository.findByRuleType("STRUCTURED");
        List<RuleResultDTO> results = new ArrayList<>();

        for (RuleEntity rule : rules) {
            if (!rule.getRole().equals(role))
                continue;

            Integer units = vehicleSales.get(rule.getVehicleType());
            if (units == null)
                continue;

            if (units >= rule.getMinUnits() && units <= rule.getMaxUnits()) {
                BigDecimal incentive = rule.getBaseAmount()
                        .add(rule.getBonusPerUnit()
                                .multiply(BigDecimal.valueOf(units - rule.getMinUnits())));

                results.add(new RuleResultDTO(
                        rule.getRuleId(),
                        incentive,
                        "STRUCTURED"));
            }
        }
        return results;
    }
}