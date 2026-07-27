package com.employee.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @Value("${employee.name}")
    private String employeeName;

    @Value("${employee.company}")
    private String company;

    @Value("${company.environment}")
    private String environment;

    @GetMapping("/employee")
    public String employee() {
        return employeeName + " works at " + company + " - Environment: " + environment;
    }
}
