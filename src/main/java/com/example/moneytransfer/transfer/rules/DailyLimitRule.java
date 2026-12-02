package com.example.moneytransfer.transfer.rules;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component 
@Order(2)
public class DailyLimitRule implements TransferRule {
	private final TransferLimits limits;

	public DailyLimitRule(TransferLimits limits) {
		this.limits = limits;
	}

	public String name() {
		return "Daily limit";
	}

	public boolean isViolated(TransferContext c) {
		return c.sentTodayBySource().add(c.amount()).compareTo(limits.daily()) > 0;
	}
}
