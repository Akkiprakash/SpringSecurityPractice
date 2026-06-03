package com.telusko.service;

import com.telusko.model.Users;
import com.telusko.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService
{
    @Autowired
    private UserRepo repo;
    private BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(12);
    public Users registerUser(Users user)
    {
        // saving the password in the database in encrypted form
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
}
