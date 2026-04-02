package com.fidzulu.user.business.service;

import com.fidzulu.user.dto.response.UserDTO;
import com.fidzulu.user.model.User;

public interface UserService {
    UserDTO findById(int userId);
    UserDTO findByUsername(String username);
    UserDTO createUser(User user);
    void updateUser(User user);
    void deactivateUser(int userId);
    boolean isUsernameAvailable(String username);
    UserDTO authenticate(String username, String rawPassword);
    String hashPassword(String rawPassword);
    boolean verifyPassword(String rawPassword, String passwordHash);
}
