package com.xpens.springboot.model.request;

import lombok.Data;

import java.time.LocalDate;
import java.time.YearMonth;

@Data
public class EarningReqDto {
    private String name;
    // Salary

    private Double amount;

    private YearMonth period;
    // 2026-06

    private LocalDate receivedDate;
}
