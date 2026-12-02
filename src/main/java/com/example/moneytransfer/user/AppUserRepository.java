package com.example.moneytransfer.user;


import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, UUID> {
   
	boolean existsByEmail(String email);
 
}
