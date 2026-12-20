package com.example.demo.student;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDate;
import java.util.List;

import com.example.demo.student.Student;


@RestController
public class StudentController{
    
    public final StudentService studentservice;
    
    @Autowired
    public StudentController(StudentService studentservice) 
    {
        this.studentservice=studentservice;
    }
    @GetMapping("/")
    public List<Student> getStudents(){
        return studentservice.getStudents();
    }
}