package com.springboot.springsqlrelation.DataManage;

import com.springboot.springsqlrelation.Entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface CompanyData extends JpaRepository<CompanyEntity, Integer> {
}
