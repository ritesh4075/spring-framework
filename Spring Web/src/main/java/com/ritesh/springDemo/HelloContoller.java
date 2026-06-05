package com.ritesh.springDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloContoller {
    @GetMapping("/")
    public String hello(){
        return "Hello, Good Morning! how are you doing?";
    }
}
