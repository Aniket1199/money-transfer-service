package com.example.moneytransfer.transfer.exchange;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.example.moneytransfer.common.ExchangeRateUnavailableException;

@Component
public class FrankfurterExchangeRateClient implements ExchangeRateClient {
	private final RestClient client;

	public FrankfurterExchangeRateClient(@Value("${exchange.base-url:https://api.frankfurter.dev/v1}") String baseUrl,
			@Value("${exchange.timeout-ms:3000}") int timeoutMs) {
		var factory = new SimpleClientHttpRequestFactory();
		factory.setConnectTimeout(timeoutMs);
		factory.setReadTimeout(timeoutMs);
		this.client = RestClient.builder().baseUrl(baseUrl).requestFactory(factory).build();
	}

	@Override
	public BigDecimal getRate(String from, String to) {
		try {
			Rates body = client.get().uri("/latest?base={f}&symbols={t}", from, to).retrieve().body(Rates.class);
			BigDecimal rate = (body == null || body.rates() == null) ? null : body.rates().get(to);
			if (rate == null)
				throw new ExchangeRateUnavailableException(from, to);
			return rate;
		} catch (RestClientException e) {
			throw new ExchangeRateUnavailableException(from, to);
		}
	}

}
