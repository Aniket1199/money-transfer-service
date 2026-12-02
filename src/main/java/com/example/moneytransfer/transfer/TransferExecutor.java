package com.example.moneytransfer.transfer;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


import java.util.UUID;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.moneytransfer.account.Account;
import com.example.moneytransfer.account.AccountRepository;
import com.example.moneytransfer.common.InsufficientBalanceException;
import com.example.moneytransfer.common.RulesViolatedException;
import com.example.moneytransfer.transfer.rules.TransferContext;
import com.example.moneytransfer.transfer.rules.TransferRuleEngine;

@Component
public class TransferExecutor {
	private final AccountRepository accounts;
	private final TransferRepository transfers;
	private final TransferRuleEngine rules;
	private final Clock clock;
	// constructor injection for all four
	public TransferExecutor(AccountRepository accounts, TransferRepository transfers, TransferRuleEngine rules,
			Clock clock) {
		super();
		this.accounts = accounts;
		this.transfers = transfers;
		this.rules = rules;
		this.clock = clock;
	}
	@Transactional
	public Transfer execute(UUID sourceId, UUID targetId, BigDecimal amount, BigDecimal rate) {
		Map<UUID, Account> locked = accounts.findAllForUpdate(List.of(sourceId, targetId)).stream()
				.collect(Collectors.toMap(Account::getId, a -> a));
		Account source = locked.get(sourceId);
		Account target = locked.get(targetId);

		Instant startOfDay = LocalDate.now(clock).atStartOfDay(ZoneOffset.UTC).toInstant();
		BigDecimal sentToday = transfers.sumSentSince(sourceId, TransferStatus.SUCCESS, startOfDay);
		
		List<String> violated = rules.violations(new TransferContext(source, target, amount, sentToday));
		if (!violated.isEmpty())
			throw new RulesViolatedException(violated);
		if (!source.hasSufficientBalance(amount))
			throw new InsufficientBalanceException();

		BigDecimal received = rate == null ? amount : amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
		source.debit(amount);
		target.credit(received);
		return transfers.save(Transfer.success(source, target, amount, received, rate));
	}

	

}
