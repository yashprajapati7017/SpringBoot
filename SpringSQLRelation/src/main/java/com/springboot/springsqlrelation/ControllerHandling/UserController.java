package com.springboot.springsqlrelation.ControllerHandling;

import com.springboot.springsqlrelation.Entity.UserEntity;
import com.springboot.springsqlrelation.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/user/{id}")
    public ResponseEntity<UserEntity> create(@RequestBody UserEntity userEntity,@PathVariable int id) {
        userService.create(userEntity,id);
        return ResponseEntity.status(HttpStatus.CREATED).body(userEntity);
    }

    @PostMapping("/user")
    public ResponseEntity<UserEntity>create(@RequestBody UserEntity userEntity,
                                            @RequestParam("CompanyName") String companyName) {

        userService.create(userEntity,companyName);
        return ResponseEntity.status(HttpStatus.CREATED).body(userEntity);
    }

}


