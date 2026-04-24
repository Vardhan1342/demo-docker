package com.example.demo_docker.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo_docker.Model.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
