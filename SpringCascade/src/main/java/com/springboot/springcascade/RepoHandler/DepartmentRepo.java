package com.springboot.springcascade.RepoHandler;

import com.springboot.springcascade.EntityHandling.Department;
import com.springboot.springcascade.data.DepartmentData;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepo {

    private DepartmentData departmentData;

    public DepartmentRepo(DepartmentData departmentData) {
        this.departmentData = departmentData;
    }

    public Department save(Department department) {
        return departmentData.save(department);
    }

}
