package com.springboot.springcascade.ControllerHandler;

import com.springboot.springcascade.EntityHandling.Department;
import com.springboot.springcascade.ServerHanding.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DepartmentController {

    private DepartmentService departmentService;

    DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/department")
    public ResponseEntity<Department> create(@RequestBody Department department) {
        departmentService.create(department);
        return ResponseEntity.status(HttpStatus.CREATED).body(department);
    }

}
