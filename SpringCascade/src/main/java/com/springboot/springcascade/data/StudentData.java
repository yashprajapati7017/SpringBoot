package com.springboot.springcascade.data;

import com.springboot.springcascade.EntityHandling.Student;
import org.springframework.data.repository.CrudRepository;

public interface StudentData extends CrudRepository<Student, Integer> {
}
