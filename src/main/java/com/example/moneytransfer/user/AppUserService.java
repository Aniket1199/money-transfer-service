package com.example.moneytransfer.user;

import org.springframework.stereotype.Service;

import com.example.moneytransfer.common.ConflictException;

import jakarta.transaction.Transactional;

@Service
public class AppUserService {
	private final AppUserRepository users;
    public AppUserService(AppUserRepository users) { this.users = users; }

    @Transactional
    public AppUser create(String name, String email) {
        if (users.existsByEmail(email)) throw new ConflictException("Email already registered");
        return users.save(new AppUser(name, email));
    }

}
