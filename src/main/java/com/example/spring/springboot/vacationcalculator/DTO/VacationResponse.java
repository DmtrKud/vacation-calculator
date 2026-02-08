package com.example.spring.springboot.vacationcalculator.DTO;

import java.math.BigDecimal;

public class VacationResponse {

    private BigDecimal vacationPay;

    public VacationResponse(BigDecimal vacationPay) {
        this.vacationPay = vacationPay;
    }

    public BigDecimal getVacationPay() {
        return vacationPay;
    }

    public void setVacationPay(BigDecimal vacationPay) {
        this.vacationPay = vacationPay;
    }
}