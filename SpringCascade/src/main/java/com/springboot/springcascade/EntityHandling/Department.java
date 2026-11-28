package com.springboot.springcascade.EntityHandling;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "departmentCascade")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer DepartmentId;
    private String name;

    @OneToMany(mappedBy = "department",
            cascade = CascadeType.PERSIST)
    private List<Student> students=new ArrayList<>();

}
