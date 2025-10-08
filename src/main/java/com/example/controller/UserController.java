package com.example.controller;

import com.example.dto.LoginRequest;
import com.example.entity.User;
import com.example.service.IUserService;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;

    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody LoginRequest loginRequest, HttpSession session){
        User user=userService.findUser(loginRequest);
        if(user!=null){
            return new ResponseEntity<>(session.getId(), HttpStatus.OK);
        }
        return new ResponseEntity<>("Please provide correct details", HttpStatus.BAD_REQUEST);
    }
    @PostMapping("/register")
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User user1 = userService.createUser(user);
        if (user1 != null) {
            return new ResponseEntity<>(user1, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.CONFLICT);

    }
}
