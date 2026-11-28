package com.springboot.springsqlrelation.DataManage;

import com.springboot.springsqlrelation.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface UserData extends JpaRepository<UserEntity, Integer> {
}
