package com.example.incentive_system.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "rules")
@Getter
@Setter
public class RuleEntity {

    @Id
    private String ruleId;

    private String ruleType;
    private String role;
    private String vehicleType;

    private Integer minUnits;
    private Integer maxUnits;

    private BigDecimal baseAmount;
    private BigDecimal bonusPerUnit;

    private Integer priority;
    private LocalDate validFrom;
    private LocalDate validTo;
}