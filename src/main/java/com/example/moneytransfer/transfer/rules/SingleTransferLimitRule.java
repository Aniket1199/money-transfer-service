package com.example.moneytransfer.transfer.rules;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class SingleTransferLimitRule implements TransferRule {
	private final TransferLimits limits;

	public SingleTransferLimitRule(TransferLimits limits) {
		this.limits = limits;
	}

	public String name() {
		return "Single transfer limit";
	}

	public boolean isViolated(TransferContext c) {
		
		return c.amount().compareTo(limits.single()) > 0;
		
	}
}
