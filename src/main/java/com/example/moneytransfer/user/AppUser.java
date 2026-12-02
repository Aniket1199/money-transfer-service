package com.example.moneytransfer.user;

import java.util.UUID;

import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class AppUser {
	  @Id
	  @GeneratedValue(strategy = GenerationType.UUID) 
	  private UUID id;
	  
	  @Column(nullable = false) 
	  private String name;
	    
	  @Column(nullable = false, unique = true)
	  private String email;
	  
	   public UUID getId() {
		return id;
	}
	public void setId(UUID id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	protected AppUser() {}
	   public AppUser(String name, String email) {
	    	this.name = name; this.email = email;
	    	}
}
