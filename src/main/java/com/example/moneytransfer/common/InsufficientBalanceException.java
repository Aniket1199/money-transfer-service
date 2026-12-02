package com.example.moneytransfer.common;

import org.springframework.http.HttpStatus;

public class InsufficientBalanceException extends ApiException {
    public InsufficientBalanceException() { super(HttpStatus.UNPROCESSABLE_ENTITY, "Insufficient balance"); }
}
