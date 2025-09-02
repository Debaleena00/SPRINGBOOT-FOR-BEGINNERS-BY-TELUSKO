package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String SayH(){
        return "hello Debaleena";
    }
    @GetMapping("/Welcome")
    public String W(){
        return "Welcome to springBoot !!!";
    }
}
