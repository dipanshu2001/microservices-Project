package com.microservice.UserService.Services;

import com.microservice.UserService.Entities.User;
import java.util.List;

public interface UserService {
    User saveUser(User user);
    List<User> getAllUser();
    User getUserById(String userId);
}
