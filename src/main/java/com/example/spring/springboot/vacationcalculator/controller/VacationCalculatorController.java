package com.example.spring.springboot.vacationcalculator.controller;

import com.example.spring.springboot.vacationcalculator.DTO.VacationRequest;
import com.example.spring.springboot.vacationcalculator.DTO.VacationResponse;
import com.example.spring.springboot.vacationcalculator.service.Impl.VacationCalculatorServiceImpl;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculate")
@Validated
public class VacationCalculatorController {

    private final VacationCalculatorServiceImpl service;

    public VacationCalculatorController(VacationCalculatorServiceImpl service) {
        this.service = service;
    }

    @GetMapping
    public VacationResponse calculate(@Valid VacationRequest request) {
        return new VacationResponse(service.calculate(request));
    }
}
