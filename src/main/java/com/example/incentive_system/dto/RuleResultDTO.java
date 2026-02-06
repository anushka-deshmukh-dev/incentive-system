package com.example.incentive_system.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class RuleResultDTO {
    private String ruleId;
    private BigDecimal amount;
    private String ruleType;
}