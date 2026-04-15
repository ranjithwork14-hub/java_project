package com.example.sample_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sample_project.model.Student;

@Repository
public interface StudRepository extends JpaRepository<Student, Long> {
    
}
