package com.example.moneytransfer.accountdto;

import java.math.BigDecimal;

import java.util.UUID;

import com.example.moneytransfer.account.Account;

public record AccountResponse(UUID id, UUID userId, String currency, BigDecimal balance) {
    public static AccountResponse from(Account a) {
        return new AccountResponse(a.getId(), a.getOwner().getId(), a.getCurrency(), a.getBalance());
    }
} 
