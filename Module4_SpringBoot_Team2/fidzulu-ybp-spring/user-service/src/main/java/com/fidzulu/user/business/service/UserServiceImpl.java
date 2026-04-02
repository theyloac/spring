package com.fidzulu.user.business.service;

import com.fidzulu.user.dto.response.UserDTO;
import com.fidzulu.user.model.User;

public class UserServiceImpl implements UserService {

    @Override
    public UserDTO findById(int userId) {
        return null;
    }

    @Override
    public UserDTO findByUsername(String username) {
        return null;
    }

    @Override
    public UserDTO createUser(User user) {
        return null;
    }

    @Override
    public void updateUser(User user) {
        // TODO: validate and update
    }

    @Override
    public void deactivateUser(int userId) {
        // TODO: fetch, deactivate, persist
    }

    @Override
    public boolean isUsernameAvailable(String username) {
        return false;
    }

    @Override
    public UserDTO authenticate(String username, String rawPassword) {
        return null;
    }

    @Override
    public String hashPassword(String rawPassword) {
        return null;
    }

    @Override
    public boolean verifyPassword(String rawPassword, String passwordHash) {
        return false;
    }
}
