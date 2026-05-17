package com.nhatanh.SpringSercurity.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.nhatanh.SpringSercurity.model.MyUserDetails;
import com.nhatanh.SpringSercurity.model.Users;
import com.nhatanh.SpringSercurity.repository.UserRepo;

@Service
public class MyUserDetailService implements UserDetailsService {

    private final UserRepo userRepo;

    public MyUserDetailService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepo.findByUsername(username);
        System.out.println("User Detail Service ở đây");

        if (user == null) {
            System.out.println("User null");
            throw new UsernameNotFoundException("user not found");
        } else
            return new MyUserDetails(user);

    }

}
