package com.desh.sec.controller;

import com.desh.sec.model.HealthStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sec")
public class SecController {

    @GetMapping("/health")
    public HealthStatus health() {
        return new HealthStatus("UP");
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }
}
