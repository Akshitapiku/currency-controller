package com.currency.converter.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CurrencyController {

    @GetMapping("/hello")
    public String hello() {
        return "Currency Converter API is running";
    }

     @GetMapping("/convert")
    public String convert(
            @RequestParam double amount,
            @RequestParam String from,
            @RequestParam String to) {

        double rate = 83.0; // example rate USD -> INR
        double result = amount * rate;

        return amount + " " + from + " = " + result + " " + to;
    }

}
