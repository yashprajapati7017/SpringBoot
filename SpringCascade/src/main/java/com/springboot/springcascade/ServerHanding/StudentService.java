package com.springboot.springcascade.ServerHanding;

import com.springboot.springcascade.EntityHandling.Student;
import com.springboot.springcascade.RepoHandler.StudentRepo;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepo StudentRepo;

    public StudentService(StudentRepo StudentRepo) {
        this.StudentRepo = StudentRepo;
    }

    public Student create(Student student) {

        return StudentRepo.save(student);

    }

}
