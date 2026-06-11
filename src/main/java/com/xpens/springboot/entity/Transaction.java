package com.xpens.springboot.entity;

import com.xpens.springboot.enums.TransactionType;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document("transactions")
@Data
public class Transaction {

    @Id
    private String id;

    private String name;

    private Double amount;

    private TransactionType type;

    private LocalDate date;

    private String sourceId;
}

