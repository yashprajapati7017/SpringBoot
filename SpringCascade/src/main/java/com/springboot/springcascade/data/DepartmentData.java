package com.springboot.springcascade.data;

import com.springboot.springcascade.EntityHandling.Department;
import org.springframework.data.repository.CrudRepository;

public interface DepartmentData extends CrudRepository<Department,Integer> {
}
