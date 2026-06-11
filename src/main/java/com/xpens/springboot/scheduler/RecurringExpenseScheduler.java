package com.xpens.springboot.scheduler;

import com.xpens.springboot.entity.RecurringExpense;
import com.xpens.springboot.entity.Transaction;
import com.xpens.springboot.enums.TransactionType;
import com.xpens.springboot.repository.RecurringExpenseRepository;
import com.xpens.springboot.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class RecurringExpenseScheduler {


    private final RecurringExpenseRepository recurringRepository;

    private final TransactionRepository transactionRepository;


    @Scheduled(cron = "0 0 1 * * *")
    public void generateRecurringPayments(){


        LocalDate today = LocalDate.now();


        if(today.getDayOfMonth() != getPaymentDay(today)){
            return;
        }


        List<RecurringExpense> expenses =
                recurringRepository.findByActiveTrue();


        for(RecurringExpense expense : expenses){


            Transaction transaction = new Transaction();

            transaction.setName(expense.getName());

            transaction.setAmount(
                    expense.getAmount()
            );

            transaction.setType(
                    TransactionType.RECURRING
            );

            transaction.setDate(today);

            transaction.setSourceId(
                    expense.getId()
            );


            transactionRepository.save(transaction);

        }

    }


    private int getPaymentDay(LocalDate date){

        LocalDate payment =
                date.withDayOfMonth(25);


        while(
                payment.getDayOfWeek() == DayOfWeek.SATURDAY ||
                        payment.getDayOfWeek() == DayOfWeek.SUNDAY
        ){

            payment = payment.plusDays(1);

        }


        return payment.getDayOfMonth();

    }

}
