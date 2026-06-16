package com.example.healthcare.controller;

import java.util.Map;
import java.util.HashMap;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> user) {

        String username = user.get("username");
        String password = user.get("password");

        Map<String, String> response = new HashMap<>();

        if (username.equals("doctor_john") && password.equals("john123")) {
            response.put("token", "doctor-token");
            response.put("role", "Doctor");
        } 
        else if (username.equals("nurse_amy") && password.equals("amy123")) {
            response.put("token", "nurse-token");
            response.put("role", "Nurse");
        } 
        else if (username.equals("admin_mark") && password.equals("mark123")) {
            response.put("token", "admin-token");
            response.put("role", "Admin");
        } 
        else {
            response.put("error", "Invalid Login");
        }

        return response;
    }
}