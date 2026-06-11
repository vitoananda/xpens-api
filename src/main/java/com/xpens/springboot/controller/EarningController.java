package com.xpens.springboot.controller;

import com.xpens.springboot.entity.Earning;
import com.xpens.springboot.model.request.EarningReqDto;
import com.xpens.springboot.service.EarningService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("earnings")
@RequiredArgsConstructor
public class EarningController {

    private final EarningService service;


    @PostMapping
    public Earning save(
            @RequestBody EarningReqDto earning
    ){
        return service.save(earning);
    }
}
