package com.springboot.springsqlrelation.Repo;

import com.springboot.springsqlrelation.DataManage.CompanyData;
import com.springboot.springsqlrelation.Entity.CompanyEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CompanyRepo {

    CompanyData companyData;

    public CompanyRepo(CompanyData companyData) {
        this.companyData = companyData;
    }

    public CompanyEntity save(CompanyEntity companyEntity) {
       return companyData.save(companyEntity);
    }

    public CompanyEntity find(int id) {
        Optional<CompanyEntity> responce= companyData.findById(id);
        return responce.orElse(null);
    }

}
