package com.springboot.springsqlrelation.Repo;

import com.springboot.springsqlrelation.DataManage.UserData;
import com.springboot.springsqlrelation.Entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepo {

    private UserData userData;

    @Autowired
    public UserRepo(UserData userData) {
        this.userData = userData;
    }

    public UserEntity save(UserEntity userEntity){
        return userData.save(userEntity);
    }

}
