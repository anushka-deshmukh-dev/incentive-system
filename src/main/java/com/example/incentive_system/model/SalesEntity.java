package com.example.incentive_system.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "sales_transactions")
@Getter
@Setter
public class SalesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;
    private String branch;
    private String role;
    private String vehicleType;
    private Integer quantity;
    private LocalDate saleDate;
}