package com.springboot.springsqlrelation.ControllerHandling;

import com.springboot.springsqlrelation.Entity.CompanyEntity;
import com.springboot.springsqlrelation.Service.CompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CompanyController {

    CompanyService companyService;

    CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping("/company")
    public ResponseEntity<CompanyEntity> create(@RequestBody CompanyEntity companyEntity) {
        companyService.create(companyEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(companyEntity);
    }
}
