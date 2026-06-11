package com.xpens.springboot.controller;

import com.xpens.springboot.entity.RecurringExpense;
import com.xpens.springboot.model.request.RecurringExpenseReqDto;
import com.xpens.springboot.service.RecurringExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/recurring-expenses")
@RequiredArgsConstructor
public class RecurringExpenseController {


    private final RecurringExpenseService service;


    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody RecurringExpenseReqDto expense
    ){

        return ResponseEntity.ok(
                service.save(expense)
        );

    }


    @GetMapping
    public ResponseEntity<?> get(){

        return ResponseEntity.ok(
                service.getActiveExpenses()
        );

    }

}
