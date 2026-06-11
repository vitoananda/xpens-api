package com.xpens.springboot.service;

import com.xpens.springboot.entity.Earning;
import com.xpens.springboot.entity.Transaction;
import com.xpens.springboot.model.request.TransactionReqDto;
import com.xpens.springboot.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final ModelMapper mapper;
    private final TransactionRepository repository;

    public List<Transaction> getMonthlyTransaction(String monthFilter){

        Month month;

        if (monthFilter.isBlank()){
            month = LocalDate.now().getMonth();
        } else {
            month = Month.valueOf(monthFilter);
        }

        int year = LocalDate.now().getYear();

        LocalDate firstDay = LocalDate.of(year, month, 1);
        LocalDate lastDay = LocalDate.of(year, month, month.length(Year.isLeap(year)));

        return repository.findByDateBetween(firstDay, lastDay);
    }

    public Transaction save(
            TransactionReqDto reqDto
    ){
        Transaction transaction =
                mapper.map(reqDto, Transaction.class);
        return repository.save(transaction);

    }
}
