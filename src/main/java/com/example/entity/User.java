package com.example.entity;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class User {
    private int userId;
    private String name;
    private String email;
    private String password;
}
