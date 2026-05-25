package com.example.it211ss7b3.controller;

import com.example.fintech.service.TransactionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final TransactionService service;

    public DemoController(TransactionService service) {
        this.service = service;
    }

    @GetMapping("/withdraw")
    public String withdraw(@RequestParam double amount,
                           @RequestParam String otp) {
        return service.withdraw(amount, otp);
    }

    @GetMapping("/transfer")
    public String transfer(@RequestParam String to,
                           @RequestParam double amount,
                           @RequestParam String otp) {
        return service.transfer(to, amount, otp);
    }

    @GetMapping("/balance")
    public String balance() {
        return service.getBalance();
    }
}