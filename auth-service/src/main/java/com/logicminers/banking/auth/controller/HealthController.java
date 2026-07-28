package com.logicminers.banking.auth.controller;


import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("api/v1/health")
    public String health(){
        return "Auth Service is Runing Succesfully";

    }
}
