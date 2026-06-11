package com.xpens.springboot.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.YearMonth;

@Document("earnings")
@Data
public class Earning {

    @Id
    private String id;

    private String name;
    // Salary

    private Double amount;

    private String period;
    // 2026-06

    private LocalDate receivedDate;
}
