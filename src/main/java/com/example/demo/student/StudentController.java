package com.example.demo.student;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.time.LocalDate;
import java.util.List;

import com.example.demo.student.Student;

@CrossOrigin(origins = "*")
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
    @PostMapping("/")
    public Student getRegisterd(@RequestBody Student student){
        return studentservice.addNewStudents(student);
    }

}