package com.example.demo_spring_for_train.service.Impl;

import com.example.demo_spring_for_train.entities.StudentEntity;
import com.example.demo_spring_for_train.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    List<StudentEntity> studentList = new ArrayList<>();

    @Override
    public ResponseEntity<StudentEntity> createStudent(StudentEntity student) {
        if(studentList.stream().anyMatch(s -> s.getEmail().equals(student.getEmail()))) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        studentList.add(student);

        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @Override
    public List<StudentEntity> findAllStudents() {
        return List.of();
    }

    @Override
    public StudentEntity findStudentById(Long id) {
        return null;
    }

    @Override
    public List<StudentEntity> findAllStudentsByName(String name) {
        return List.of();
    }

    @Override
    public StudentEntity updateStudent(StudentEntity student) {
        return null;
    }

    @Override
    public String deleteStudentById(Long id) {
        return "";
    }
}
