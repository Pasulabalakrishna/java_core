package com.example.service.impl;

import com.example.dto.LoginRequest;
import com.example.entity.User;
import com.example.repository.IUserRepo;
import com.example.service.IUserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class UserService implements IUserService {

    private final IUserRepo userRepo;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(IUserRepo userRepo, BCryptPasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User createUser(User user) {
        User user1 = userRepo.findByEmail(user.getEmail());
        if (user1!=null) {
            return null;
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    @Override
    public User findUser(LoginRequest loginRequest) {
        User user=userRepo.findByEmail(loginRequest.getEmail());
        if(user.getEmail().equals(loginRequest.getEmail()) && user.getPassword().equals(loginRequest.getPassword())){
            return user;
        }
        return null;
    }

}
