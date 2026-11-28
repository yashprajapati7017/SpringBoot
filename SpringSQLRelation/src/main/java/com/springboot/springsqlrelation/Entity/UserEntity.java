package com.springboot.springsqlrelation.Entity;

import com.springboot.springsqlrelation.Service.CompanyService;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer UserId;
    private String UserName;
    private String UserRole;
    @ManyToOne
    @JoinColumn(name ="CompanyId")
    CompanyEntity companyEntity;


}
