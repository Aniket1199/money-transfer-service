package com.example.moneytransfer.MoneyTransferService;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import com.example.moneytransfer.account.Account;
import com.example.moneytransfer.transfer.rules.CrossCurrencyLimitRule;
import com.example.moneytransfer.transfer.rules.DailyLimitRule;
import com.example.moneytransfer.transfer.rules.SingleTransferLimitRule;
import com.example.moneytransfer.transfer.rules.TransferContext;
import com.example.moneytransfer.transfer.rules.TransferLimits;
import com.example.moneytransfer.transfer.rules.TransferRuleEngine;

public class TransferRulesTest {
	private final TransferLimits limits = new TransferLimits(new BigDecimal("1000"), new BigDecimal("2500"),
			new BigDecimal("500"));
	private final TransferRuleEngine engine = new TransferRuleEngine(List.of(new SingleTransferLimitRule(limits),
			new DailyLimitRule(limits), new CrossCurrencyLimitRule(limits)));

	private TransferContext ctx(String srcCur, String tgtCur, String amount, String sentToday) {
		return new TransferContext(new Account(null, srcCur, new BigDecimal("9999")),
				new Account(null, tgtCur, BigDecimal.ZERO), new BigDecimal(amount), new BigDecimal(sentToday));
	}

	@Test
	void exampleFromAssignmentViolatesSingleAndCrossCurrency() {
		assertThat(engine.violations(ctx("EUR", "USD", "1200", "0"))).containsExactly("Single transfer limit",
				"Cross-currency limit");
	}

	@Test
	void exactlyAtLimitsIsAllowed() {
		assertThat(engine.violations(ctx("EUR", "EUR", "1000", "1500"))).isEmpty();
	}

	@Test
	void dailyTotalOverLimitIsRejected() {
		assertThat(engine.violations(ctx("EUR", "EUR", "900", "1700"))).containsExactly("Daily limit");
	}

}
