package com.xpens.springboot.controller;

import com.xpens.springboot.entity.Transaction;
import com.xpens.springboot.model.request.TransactionReqDto;
import com.xpens.springboot.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;


    @PostMapping
    public Transaction save(
            @RequestBody TransactionReqDto transaction
    ){
        return service.save(transaction);
    }


    @GetMapping("/monthly")
    public List<Transaction> getMonthlyTransaction(
            @RequestParam(required = false) String month
    ){
        return service.getMonthlyTransaction(month);
    }
}
