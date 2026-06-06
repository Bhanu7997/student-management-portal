package com.codinghub.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codinghub.Entity.Student;
import com.codinghub.Repo.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepo repo;

    // ✅ ADD
    @Override
    public Student save(Student student) {

        if (repo.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        return repo.save(student);
    }

    // ✅ UPDATE
    @Override
    public Student update(Long id, Student student) {

        Student existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (!existing.getEmail().equals(student.getEmail())) {
            if (repo.existsByEmail(student.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
        }

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setSection(student.getSection());
        existing.setMarks(student.getMarks());

        return repo.save(existing);
    }

    @Override
    public List<Student> findAll() {
        return repo.findAll();
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
