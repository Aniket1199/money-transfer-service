package com.example.moneytransfer.user;

import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.moneytransfer.account.AccountService;
import com.example.moneytransfer.accountdto.AccountResponse;
import com.example.moneytransfer.accountdto.CreateAccountRequest;
import com.example.moneytransfer.userdto.CreateUserRequest;
import com.example.moneytransfer.userdto.UserResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	private final AppUserService users; 
	private final AccountService accounts;
    // constructor injection
    public UserController(AppUserService users, AccountService accounts) {
        this.users = users;
        this.accounts = accounts;
    }

    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody CreateUserRequest r) {
    	
        return UserResponse.from(users.create(r.name(), r.email()));
    }

    @PostMapping("/{userId}/accounts") @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse openAccount(@PathVariable UUID userId, @Valid @RequestBody CreateAccountRequest r) {
       
    	return AccountResponse.from(accounts.open(userId, r.currency(), r.openingBalance()));
    }

}
