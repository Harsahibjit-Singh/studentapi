package com.example.studentapi.repository;

import java.util.List;  

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.studentapi.model.Student;  

public interface StudentRepository extends MongoRepository<Student, String> {
    List<Student> findByName(String name);
}

