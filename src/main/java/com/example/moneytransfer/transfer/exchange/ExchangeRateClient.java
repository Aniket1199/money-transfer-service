package com.example.moneytransfer.transfer.exchange;

import java.math.BigDecimal;

public interface ExchangeRateClient {
	BigDecimal getRate(String from, String to); // 1 unit of from = rate units of to
}
