package com.example.moneytransfer.common;

import org.springframework.http.HttpStatus;

public class ExchangeRateUnavailableException extends ApiException {
	public ExchangeRateUnavailableException(String from, String to) {
		super(HttpStatus.SERVICE_UNAVAILABLE, "Exchange rate unavailable for " + from + " to " + to);
	}
}
