package com.xpens.springboot.service;

import com.xpens.springboot.entity.Earning;
import com.xpens.springboot.entity.RecurringExpense;
import com.xpens.springboot.model.request.EarningReqDto;
import com.xpens.springboot.repository.EarningRepository;
import com.xpens.springboot.repository.RecurringExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EarningService {
    private final ModelMapper mapper;
    private final EarningRepository repository;

    public Earning save(EarningReqDto reqDto){

        Earning earning =
                mapper.map(reqDto, Earning.class);

        return repository.save(earning);
    }

}
