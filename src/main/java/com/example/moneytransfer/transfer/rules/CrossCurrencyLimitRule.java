package com.example.moneytransfer.transfer.rules;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component 
@Order(3)
public class CrossCurrencyLimitRule implements TransferRule {
	private final TransferLimits limits;

	public CrossCurrencyLimitRule(TransferLimits limits) {
		this.limits = limits;
	}

	public String name() {
		return "Cross-currency limit";
	}

	public boolean isViolated(TransferContext c) {
		return c.crossCurrency() && c.amount().compareTo(limits.crossCurrency()) > 0;
	}

}
