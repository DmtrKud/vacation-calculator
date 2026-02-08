package com.example.spring.springboot.vacationcalculator.service.Impl;

import com.example.spring.springboot.vacationcalculator.DTO.VacationRequest;
import com.example.spring.springboot.vacationcalculator.calendar.HolidayCalendar;
import com.example.spring.springboot.vacationcalculator.exception.VacationValidationException;
import com.example.spring.springboot.vacationcalculator.service.VacationCalculatorService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
public class VacationCalculatorServiceImpl implements VacationCalculatorService {

    public static final BigDecimal AVG_DAYS_IN_MONTH = BigDecimal.valueOf(29.3);

    private final HolidayCalendar holidayCalendar;

    public VacationCalculatorServiceImpl(HolidayCalendar holidayCalendar) {
        this.holidayCalendar = holidayCalendar;
    }

    public static BigDecimal vacationPay;

    @Override
    public BigDecimal calculate(VacationRequest request) {
        validate(request);

        int payableDays = request.getVacationDays() == null
                ? calculateWorkingDays(request.getStartDate(), request.getEndDate())
                : request.getVacationDays();

        BigDecimal dailySalary = request.getAvgSalary()
                .divide(AVG_DAYS_IN_MONTH, 2, RoundingMode.HALF_UP);

        return dailySalary
                .multiply(BigDecimal.valueOf(payableDays))
                .setScale(2, RoundingMode.HALF_UP);
    }

    private void validate(VacationRequest request) {
        if (request.getVacationDays() == null &&
                (request.getStartDate() == null || request.getEndDate() == null)) {
            throw new VacationValidationException(
                    "Нужно указать либо количество дней отпуска, либо даты начала и окончания");
        }
    }

    private int calculateWorkingDays(LocalDate start, LocalDate end) {
        int count = 0;
        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            if (holidayCalendar.isWorkingDay(date)) {
                count++;
            }
        }
        return count;
    }

}
