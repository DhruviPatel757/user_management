package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class TestController {
    @GetMapping("/hello")
    public String hello() {
        return "backend is working";
    }
    @GetMapping("/test")
    public String test() {
        return "user api working";
    }
    @GetMapping("/admin/test")
    public String adminOnly() {
        return "Admin access";
    }
    
}
