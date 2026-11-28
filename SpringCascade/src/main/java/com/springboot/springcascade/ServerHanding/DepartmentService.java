package com.springboot.springcascade.ServerHanding;

import com.springboot.springcascade.EntityHandling.Department;
import com.springboot.springcascade.EntityHandling.Student;
import com.springboot.springcascade.RepoHandler.DepartmentRepo;
import com.springboot.springcascade.RepoHandler.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentService {

    private DepartmentRepo  departmentRepo;
    private StudentRepo studentRepo;

    public DepartmentService(DepartmentRepo departmentRepo, StudentRepo studentRepo) {
        this.departmentRepo = departmentRepo;
        this.studentRepo = studentRepo;
    }

        public Department create(Department department) {

            Student student = new Student();
            student.setName("aman");
            student.setAge(20);
            student.setDepartment(department);

            Student student1 = new Student();
            student1.setName("ankit");
            student1.setAge(20);
            student1.setDepartment(department);

            Student student2 = new Student();
            student2.setName("Sagar");
            student2.setAge(20);
            student2.setDepartment(department);

            Student student3 = new Student();
            student3.setName("angat");
            student3.setAge(20);
            student3.setDepartment(department);

            // Add all students to Department
            department.setStudents(
                    new ArrayList<>(
                            List.of(student, student1, student2, student3)
                    )
            );

            // Save Department and automatically save Students
            return departmentRepo.save(department);
        }

}
