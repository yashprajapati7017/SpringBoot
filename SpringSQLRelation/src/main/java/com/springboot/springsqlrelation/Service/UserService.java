package com.springboot.springsqlrelation.Service;

import com.springboot.springsqlrelation.Entity.CompanyEntity;
import com.springboot.springsqlrelation.Entity.UserEntity;
import com.springboot.springsqlrelation.Repo.CompanyRepo;
import com.springboot.springsqlrelation.Repo.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepo userRepo;
    private CompanyRepo companyRepo;

    public UserService(UserRepo userRepo, CompanyRepo companyRepo) {
        this.userRepo = userRepo;
        this.companyRepo = companyRepo;
    }

    public UserEntity create(UserEntity userEntity,int id) {
        CompanyEntity companyEntity= companyRepo.find(id);
        userEntity.setCompanyEntity(companyEntity);
        return userRepo.save(userEntity);
    }

    public UserEntity create(UserEntity userEntity,String companyName) {
        CompanyEntity companyEntity=new CompanyEntity();
        companyEntity.setCompanyName(companyName);
        companyRepo.save(companyEntity);
        userEntity.setCompanyEntity(companyEntity);
        return userRepo.save(userEntity);
    }
}
