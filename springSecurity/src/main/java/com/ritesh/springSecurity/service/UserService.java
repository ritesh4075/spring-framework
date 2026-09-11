package com.ritesh.springSecurity.service;

import com.ritesh.springSecurity.model.Users;
import com.ritesh.springSecurity.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;

    // Here we are direct hashing the password so we don't have to do manually
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);


    public Users register(Users user){
        String hashing = encoder.encode(user.getPassword());
        user.setPassword(hashing);
        return repo.save(user);
    }
}
