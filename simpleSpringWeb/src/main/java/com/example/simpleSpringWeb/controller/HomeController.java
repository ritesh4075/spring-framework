package com.example.simpleSpringWeb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/")
    public String greet(){
        System.out.println("is method being called?");
        return "Welcome To Spring Boot";
    }
    @RequestMapping("/about")
    public String about(){
        return "This is your Id,\n Name";
    }
}
