package com.springboot.springsqlrelation.Service;

import com.springboot.springsqlrelation.Entity.CompanyEntity;
import com.springboot.springsqlrelation.Repo.CompanyRepo;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {

    CompanyRepo companyRepo;

    CompanyService(CompanyRepo companyRepo) {
        this.companyRepo = companyRepo;
    }

    public CompanyEntity create(CompanyEntity companyEntity) {
        return companyRepo.save(companyEntity);
    }

}
