package com.nhatanh.SpringSercurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nhatanh.SpringSercurity.model.Users;

public interface UserRepo extends JpaRepository<Users, Integer> {

    Users findByUsername(String username);

}
