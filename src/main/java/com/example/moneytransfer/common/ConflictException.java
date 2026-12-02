package com.example.moneytransfer.common;

import org.springframework.http.HttpStatus;

public class ConflictException extends ApiException {
	public ConflictException(String m) {
		super(HttpStatus.CONFLICT, m);
	}
}
