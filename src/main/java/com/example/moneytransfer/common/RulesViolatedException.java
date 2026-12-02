package com.example.moneytransfer.common;

import java.util.List;

import org.springframework.http.HttpStatus;

public class RulesViolatedException extends ApiException {
    public RulesViolatedException(List<String> rules) {
        super(HttpStatus.UNPROCESSABLE_ENTITY, "Rules violated: " + String.join(", ", rules));
    }
}

