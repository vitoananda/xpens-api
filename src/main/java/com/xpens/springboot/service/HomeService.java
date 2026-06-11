package com.xpens.springboot.service;

import com.xpens.springboot.entity.Earning;
import com.xpens.springboot.entity.Transaction;
import com.xpens.springboot.model.response.HomeDto;
import com.xpens.springboot.repository.EarningRepository;
import com.xpens.springboot.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalAdjusters;

@Service
@RequiredArgsConstructor
public class HomeService {
    private final EarningRepository earningRepository;
    private final TransactionRepository transactionRepository;

    public HomeDto getDashboard(
            int year,
            int month
    ){

        double income =
                earningRepository
                        .findByPeriod(
                                YearMonth.of(year, month).toString()
                        )
                        .stream()
                        .mapToDouble(Earning::getAmount)
                        .sum();


        LocalDate start =
                LocalDate.of(year, month, 1);

        LocalDate end =
                start.with(
                        TemporalAdjusters.lastDayOfMonth()
                );


        double expense =
                transactionRepository
                        .findByDateBetween(
                                start,
                                end
                        )
                        .stream()
                        .mapToDouble(Transaction::getAmount)
                        .sum();


        return new HomeDto(
                income,
                expense,
                income - expense
        );
    }
}
