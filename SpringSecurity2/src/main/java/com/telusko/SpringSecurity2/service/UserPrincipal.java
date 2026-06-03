package com.telusko.SpringSecurity2.service;

import com.telusko.SpringSecurity2.model.Users;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

//@Service
public class UserPrincipal implements UserDetails {
    private Users user;
        public UserPrincipal(Users user) {
            this.user = user;
            // Initialize the UserPrincipal with the Users object
        }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public @Nullable String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getName();
    }
}
