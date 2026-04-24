package com.example.demo_docker.Contoroller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_docker.Model.Student;
import com.example.demo_docker.Service.StudentService;

@RestController
public class StudentController {
    
    @Autowired
    private  StudentService studentService;
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }


    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        System.out.println("Getting all students...");
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }
    
    @PostMapping("/add")
    public ResponseEntity<String> addStudent(@RequestBody Student student) {
        studentService.addStudent(student);
        return ResponseEntity.ok("Student added successfully");
    }
}
