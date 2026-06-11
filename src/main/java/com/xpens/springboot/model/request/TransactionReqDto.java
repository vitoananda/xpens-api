package com.xpens.springboot.model.request;

import com.xpens.springboot.enums.TransactionType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TransactionReqDto {
    private String name;

    private Double amount;

    private TransactionType type;

    private LocalDate date;
}
