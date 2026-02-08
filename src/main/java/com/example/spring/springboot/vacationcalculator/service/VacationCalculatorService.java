package com.example.spring.springboot.vacationcalculator.service;

import com.example.spring.springboot.vacationcalculator.DTO.VacationRequest;

import java.math.BigDecimal;

public interface VacationCalculatorService {
    BigDecimal calculate(VacationRequest request);
}
