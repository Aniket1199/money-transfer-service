package com.example.moneytransfer.common;

import org.springframework.http.HttpStatus;

public class BadRequestException extends ApiException {
	public BadRequestException(String m) {
		super(HttpStatus.BAD_REQUEST, m);
	}
}
