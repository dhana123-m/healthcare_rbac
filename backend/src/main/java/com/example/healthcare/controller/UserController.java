package com.example.healthcare.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.healthcare.model.User;
import com.example.healthcare.repository.UserRepository;

@RestController
@CrossOrigin("origins=http://localhost:3000")
public class UserController {

    @Autowired
    UserRepository repo;

    @GetMapping("/users")
    public List<User> getUsers() {
        return repo.findAll();
    }
}