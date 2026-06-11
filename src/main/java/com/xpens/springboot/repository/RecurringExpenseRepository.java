package com.xpens.springboot.repository;

import com.xpens.springboot.entity.RecurringExpense;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RecurringExpenseRepository extends MongoRepository<RecurringExpense,String> {
    List<RecurringExpense> findByActiveTrue();
}
