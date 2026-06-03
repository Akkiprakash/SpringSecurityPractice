package com.telusko.SpringSecurity2.controller;

import com.telusko.SpringSecurity2.model.Users;
import com.telusko.SpringSecurity2.service.UserSerive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    private UserSerive userSerive;

    @PostMapping("/add-user")
    public String newuser(@RequestBody Users users) {
        userSerive.addUser(users);
        return "User added successfully";
    }
    @GetMapping("/get-user/{name}")
    public String getUsers(@PathVariable String name) {
        Users user = userSerive.getUser(name);
        if (user != null) {
            return "User found: " + user.toString();
        } else {
            return "User not found";
        }
    }
    @DeleteMapping("/delete-user/{name}")
    public String deleteUser(@PathVariable String name) {
        userSerive.deleteUser(name);
        return "User deleted successfully";
    }
    @GetMapping("/get-all-users")
    public String getAllUsers() {
        return userSerive.getAllUsers().toString();
    }
}
