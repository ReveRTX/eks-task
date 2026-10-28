package com.example.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/orders")
    public String orders() {
        return "Order Service: Order #101, Status: Confirmed";
    }
}