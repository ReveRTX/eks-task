package com.example.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/products")
    public String products() {
        return "Product Service: Laptop, Phone, Headphones";
    }
}