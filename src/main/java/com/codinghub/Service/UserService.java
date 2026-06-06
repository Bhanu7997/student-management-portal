package com.codinghub.Service;

import com.codinghub.Entity.User;

public interface UserService {

    User register(User user);

    User login(String email, String password);
}
