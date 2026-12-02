package com.example.moneytransfer.account;

import java.math.BigDecimal;

import java.util.UUID;


import com.example.moneytransfer.user.AppUser;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Account {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@ManyToOne(optional = false)
	private AppUser owner;
	@Column(nullable = false, length = 3)
	private String currency;
	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal balance;

	protected Account() {
	}

	public Account(AppUser owner, String currency, BigDecimal balance) {
		this.owner = owner;
		this.currency = currency;
		this.balance = balance;
	}

	public boolean hasSufficientBalance(BigDecimal amount) {
		return balance.compareTo(amount) >= 0;
	}

	public void debit(BigDecimal amount) {
		balance = balance.subtract(amount);
	}

	public void credit(BigDecimal amount) {
		balance = balance.add(amount);
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public AppUser getOwner() {
		return owner;
	}

	public void setOwner(AppUser owner) {
		this.owner = owner;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Account(UUID id, AppUser owner, String currency, BigDecimal balance) {
		super();
		this.id = id;
		this.owner = owner;
		this.currency = currency;
		this.balance = balance;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}
}
