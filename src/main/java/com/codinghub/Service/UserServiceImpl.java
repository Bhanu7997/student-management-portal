package com.codinghub.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.codinghub.Entity.User;
import com.codinghub.Repo.UserRepo;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public User register(User user) {

        // ✅ Email already exists check
        if (userRepo.existsByEmail(user.getEmail())) {
        	throw new ResponseStatusException(
        		    HttpStatus.CONFLICT, "Email already exists"
        		);

        }

        return userRepo.save(user);
    }

    @Override
    public User login(String email, String password) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }
}
