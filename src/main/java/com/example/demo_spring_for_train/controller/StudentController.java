package com.example.demo_spring_for_train.controller;
import com.example.demo_spring_for_train.entities.StudentEntity;
import com.example.demo_spring_for_train.service.Impl.StudentServiceImpl;
import com.example.demo_spring_for_train.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

//    @Autowired
//    private StudentServiceImpl studentService;

    private StudentService studentService;
    public StudentController(StudentServiceImpl studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentEntity> create(@RequestBody StudentEntity student)
    {

        return studentService.createStudent(student);

    }



}