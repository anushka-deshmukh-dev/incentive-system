package com.example.incentive_system.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/export")
public class ExportController {

    @GetMapping("/payroll")
    public String exportPayroll() {
        return "Payroll CSV generated";
    }
}