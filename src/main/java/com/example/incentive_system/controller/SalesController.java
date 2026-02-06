package com.example.incentive_system.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sales")
public class SalesController {

    @PostMapping("/upload")
    public String uploadSales() {
        return "Sales uploaded successfully";
    }
    
}