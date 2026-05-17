package com.nhatanh.SpringSercurity.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.nhatanh.SpringSercurity.model.Users;
import com.nhatanh.SpringSercurity.repository.UserRepo;

@Service
public class UserService {

    private final UserRepo userRepo;

    private final AuthenticationManager authManager;

    private final JwtService jwtService;

    public UserService(UserRepo userRepo, AuthenticationManager authManager, JwtService jwtService) {
        this.userRepo = userRepo;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    public Users register(Users user) {

        user.setPassword((new BCryptPasswordEncoder(12)).encode(user.getPassword()));
        return userRepo.save(user);

    }

    public String verify(Users user) {

        authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        return jwtService.generateToken(user.getUsername());
    }

}
