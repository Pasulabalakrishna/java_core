package com.example.service;

import com.example.dto.LoginRequest;
import com.example.entity.User;


public interface IUserService {
    User createUser(User user);
    User findUser(LoginRequest loginRequest);
}
