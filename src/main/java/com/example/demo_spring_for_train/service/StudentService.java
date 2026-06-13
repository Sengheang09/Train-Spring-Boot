package com.example.demo_spring_for_train.service;
import com.example.demo_spring_for_train.entities.StudentEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {

    ResponseEntity<StudentEntity> createStudent(StudentEntity student);

    List<StudentEntity> findAllStudents();

    StudentEntity findStudentById(Long id);

    List<StudentEntity> findAllStudentsByName(String name);

    StudentEntity updateStudent(StudentEntity student);

    String deleteStudentById(Long id);

}
