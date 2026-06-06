package com.codinghub.Repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.codinghub.Entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

    Optional<Student> findByEmail(String email);
}
