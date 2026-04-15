package com.example.sample_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sample_project.model.Student;
import com.example.sample_project.repository.StudRepository;

@Service
public class StudService {
    @Autowired
    StudRepository stdRepo;

    public void saveData(Student std) {
        stdRepo.save(std);
    }

    public Student getUser(Long id){
        return stdRepo.findById(id).orElseThrow();
    }

    public List<Student> fetch(){
        return stdRepo.findAll();
    }
}
