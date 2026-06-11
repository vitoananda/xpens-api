package com.xpens.springboot.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("recurring_expenses")
@Data
public class RecurringExpense {

    @Id
    private String id;

    private String userId;

    private String name;

    private Double amount;

    private Integer paymentDay;
    // 25

    private boolean active = true;

}
