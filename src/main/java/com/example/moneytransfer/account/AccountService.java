package com.example.moneytransfer.account;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;

import java.util.UUID;
import com.example.moneytransfer.common.NotFoundException;
import com.example.moneytransfer.common.BadRequestException;
import com.example.moneytransfer.user.AppUser;
import com.example.moneytransfer.user.AppUserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
	private final AppUserRepository users;
	private final AccountRepository accounts;

	public AccountService(AppUserRepository users, AccountRepository accounts) {
		this.users = users;
		this.accounts = accounts;
	}

	@Transactional
	public Account open(UUID userId, String currency, BigDecimal openingBalance) {
		AppUser owner = users.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
		try {
			Currency.getInstance(currency);
		} catch (IllegalArgumentException e) {
			throw new BadRequestException("Unknown currency: " + currency);
		}
		BigDecimal balance = openingBalance == null ? BigDecimal.ZERO
				: openingBalance.setScale(2, RoundingMode.HALF_UP);
		return accounts.save(new Account(owner, currency, balance));
	}

	@Transactional(readOnly = true)
	public Account get(UUID id) {
		return accounts.findById(id).orElseThrow(() -> new NotFoundException("Account not found"));
	}

}
