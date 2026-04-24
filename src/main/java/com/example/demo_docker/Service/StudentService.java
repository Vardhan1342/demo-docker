package com.example.demo_docker.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo_docker.Model.Student;
import com.example.demo_docker.Repo.StudentRepo;
@Service
public class StudentService {
    
    @Autowired
    private StudentRepo studentRepo;

    public List<Student> getAllStudents() {
        return studentRepo
                .findAll();
    }
    
    public void addStudent(Student student) {
        studentRepo.save(student);
    }

    

}
