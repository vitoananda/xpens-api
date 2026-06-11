package com.xpens.springboot.repository;

import com.xpens.springboot.entity.Earning;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EarningRepository extends MongoRepository<Earning,String> {
    List<Earning> findByPeriod(String period);
}
