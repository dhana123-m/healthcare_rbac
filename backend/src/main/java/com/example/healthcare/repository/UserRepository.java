package com.example.healthcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.healthcare.model.User;

public interface UserRepository extends JpaRepository<User,Integer> {
}