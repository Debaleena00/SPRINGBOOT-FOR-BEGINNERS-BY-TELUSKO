package com.example.demo.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Lgin {
    @RequestMapping("/lg")
    public String login(){
        return "Welcome to new login page!!";
    } 
    
}
