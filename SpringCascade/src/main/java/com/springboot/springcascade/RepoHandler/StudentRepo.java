package com.springboot.springcascade.RepoHandler;

import com.springboot.springcascade.EntityHandling.Student;
import com.springboot.springcascade.data.StudentData;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepo {

    private StudentData studentData;

    public StudentRepo(StudentData studentData) {
        this.studentData = studentData;
    }

    public Student save(Student student) {
        return studentData.save(student);
    }
}
