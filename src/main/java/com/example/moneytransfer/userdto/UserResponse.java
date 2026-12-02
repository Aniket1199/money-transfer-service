package com.example.moneytransfer.userdto;

import java.time.LocalDateTime;
import com.example.moneytransfer.user.AppUser;
import java.util.UUID;

public record UserResponse(UUID id, String name, String email) {
    public static UserResponse from(AppUser u) {
        return new UserResponse(u.getId(), u.getName(), u.getEmail());
    }
}

