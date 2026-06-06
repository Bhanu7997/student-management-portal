package com.codinghub.Service;

import java.util.List;
import com.codinghub.Entity.Student;

public interface StudentService {

    Student save(Student student);

    Student update(Long id, Student student);

    List<Student> findAll();

    void delete(Long id);
}
