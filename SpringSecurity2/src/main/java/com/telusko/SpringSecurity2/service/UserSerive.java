package com.telusko.SpringSecurity2.service;

import com.telusko.SpringSecurity2.model.Users;
import com.telusko.SpringSecurity2.repository.IuserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserSerive {
    private IuserRepo repo;
        public UserSerive(IuserRepo repo) {
            this.repo = repo;
        }
        @Autowired
        private BCryptPasswordEncoder passwordEncoder;

        // for adding the user to the database
        public Users addUser(Users user){
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            return repo.save(user);
        }

        // fetching the user from the database
        public Users getUser(String name) {
            return repo.findByName(name);
        }
        // for deleting the user from the database
    @Transactional
        public void deleteUser(String name) {
            repo.deleteByName(name);
        }
        // for fetching all the users from the database
    public List<Users> getAllUsers() {
        return repo.findAll();
    }
}
