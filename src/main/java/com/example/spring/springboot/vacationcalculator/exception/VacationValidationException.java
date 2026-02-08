package com.example.spring.springboot.vacationcalculator.exception;

public class VacationValidationException extends RuntimeException {

    public VacationValidationException(String message) {
        super(message);
    }
}
