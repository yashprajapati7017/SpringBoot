package com.springboot.springcascade.ControllerHandler;

import com.springboot.springcascade.EntityHandling.Student;
import com.springboot.springcascade.ServerHanding.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private StudentService studentService;

    StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/student")
    public ResponseEntity<Student> create(@RequestBody Student student) {
        studentService.create(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

}
