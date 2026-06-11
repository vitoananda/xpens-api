package com.xpens.springboot.controller;

import com.xpens.springboot.model.response.HomeDto;
import com.xpens.springboot.service.HomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeService service;


    @GetMapping("/dashboard")
    public HomeDto getDashboard(
            @RequestParam int year,
            @RequestParam int month
    ){
        return service.getDashboard(year, month);
    }
}