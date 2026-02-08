package com.example.spring.springboot.vacationcalculator.service;

import com.example.spring.springboot.vacationcalculator.DTO.VacationRequest;
import com.example.spring.springboot.vacationcalculator.calendar.HolidayCalendar;
import com.example.spring.springboot.vacationcalculator.exception.VacationValidationException;
import com.example.spring.springboot.vacationcalculator.service.Impl.VacationCalculatorServiceImpl;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class VacationCalculatorServiceImplTest {

        private final HolidayCalendar calendar = new HolidayCalendar();
        private final VacationCalculatorService service =
                new VacationCalculatorServiceImpl(calendar);

    @Test
    void shouldCalculateVacationPayByDays() {
        VacationRequest request = new VacationRequest();
        request.setAvgSalary(BigDecimal.valueOf(50000));
        request.setVacationDays(14);

        BigDecimal result = service.calculate(request);

        assertEquals(new BigDecimal("23890.72"), result);
    }

    @Test
    void shouldCalculateVacationPayByDates() {
        VacationRequest request = new VacationRequest();
        request.setAvgSalary(BigDecimal.valueOf(55000));
        request.setStartDate(LocalDate.of(2026, 7, 2)); // понедельник
        request.setEndDate(LocalDate.of(2026, 7, 16));   // пятница

        BigDecimal result = service.calculate(request);

        assertEquals(new BigDecimal("20648.43"), result);
    }

    @Test
    void shouldThrowExceptionWhenNoVacationInfoProvided() {
        VacationRequest request = new VacationRequest();
        request.setAvgSalary(BigDecimal.valueOf(60000));

        VacationValidationException exception =
                assertThrows(
                        VacationValidationException.class,
                        () -> service.calculate(request)
                );

        assertTrue(exception.getMessage().contains("указать"));
    }
}
