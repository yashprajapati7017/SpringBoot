package com.springboot.springcascade.EntityHandling;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "studentCascade")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer StudentId;
    private String name;
    private int age;

    @ManyToOne
    @JoinColumn(name = "DepartmentId")
    @JsonBackReference
    private Department department;



}
