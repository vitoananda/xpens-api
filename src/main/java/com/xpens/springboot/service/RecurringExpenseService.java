package com.xpens.springboot.service;

import com.xpens.springboot.entity.RecurringExpense;
import com.xpens.springboot.model.request.RecurringExpenseReqDto;
import com.xpens.springboot.repository.RecurringExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecurringExpenseService {

    private final ModelMapper mapper;
    private final RecurringExpenseRepository repository;


    public List<RecurringExpense> getActiveExpenses(){
        return repository.findByActiveTrue();
    }


    public RecurringExpense save(
            RecurringExpenseReqDto reqDto
    ){
        RecurringExpense expense =
                mapper.map(reqDto, RecurringExpense.class);

        return repository.save(expense);
    }

}
