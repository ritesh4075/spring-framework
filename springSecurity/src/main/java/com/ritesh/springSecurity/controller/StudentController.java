package com.ritesh.springSecurity.controller;
import java.util.List;

import com.ritesh.springSecurity.repo.Student;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

import java.util.ArrayList;


@RestController
public class StudentController {
    List<Student> students = new ArrayList<>(List.of(
        new Student(1,"Ritesh",89),
        new Student(1,"Rohit",85),
        new Student(3,"Pooja",81)
    ));
    @GetMapping("/students")
    public List<Student> getStudent(){
        return students;
    } 

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
    @GetMapping("csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken)request.getAttribute("_csrf");
    }

    
}
