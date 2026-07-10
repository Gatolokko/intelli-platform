package com.example.awsdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AWSControllerTest {

    @GetMapping("/api/info")
    public String info() {
        return "API REST funcionando correctamente";
    }
}
