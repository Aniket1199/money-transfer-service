package com.example.moneytransfer.transfer.rules;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class TransferRuleEngine {
	private final List<TransferRule> rules;

	public TransferRuleEngine(List<TransferRule> rules) {
		this.rules = rules;
	}

	public List<String> violations(TransferContext ctx) {
		return rules.stream().filter(r -> r.isViolated(ctx)).map(TransferRule::name).toList();
	}

}
