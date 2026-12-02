package com.example.moneytransfer.transfer.rules;

import java.math.BigDecimal;

import com.example.moneytransfer.account.Account;

public record TransferContext(Account source, Account target, BigDecimal amount, BigDecimal sentTodayBySource) {
	public boolean crossCurrency() {
		return !source.getCurrency().equals(target.getCurrency());
	}
}
