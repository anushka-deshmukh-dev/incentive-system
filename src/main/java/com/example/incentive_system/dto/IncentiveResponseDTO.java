package com.example.incentive_system.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class IncentiveResponseDTO {
    private String employeeId;
    private BigDecimal totalIncentive;
    private String status;
}