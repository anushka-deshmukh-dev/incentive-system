package com.example.incentive_system.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "incentive_results")
@Getter
@Setter
public class IncentiveResultEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;
    private BigDecimal totalIncentive;
    private String status;
    private LocalDate calculationDate;
}