package com.codinghub.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codinghub.Entity.User;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
