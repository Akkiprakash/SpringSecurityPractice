package com.telusko.SpringSecurity2.repository;

import com.telusko.SpringSecurity2.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IuserRepo extends JpaRepository<Users,String> {
    Users findByName(String username);
    void deleteByName(String name);
}
