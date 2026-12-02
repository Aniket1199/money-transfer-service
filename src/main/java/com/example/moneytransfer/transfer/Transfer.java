package com.example.moneytransfer.transfer;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.example.moneytransfer.account.Account;

import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Index;

@Entity
@Table(indexes = @Index(columnList = "sourceAccountId, createdAt"))
public class Transfer {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@Column(nullable = false)
	private UUID sourceAccountId;
	@Column(nullable = false)
	private UUID targetAccountId;
	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal amountSent;
	@Column(nullable = false, length = 3)
	private String currencySent;
	@Column(precision = 19, scale = 2)
	private BigDecimal amountReceived;
	@Column(length = 3)
	private String currencyReceived;
	@Column(precision = 19, scale = 8)
	private BigDecimal exchangeRate; // null if same currency
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TransferStatus status;
	private String failureReason;
	@Column(nullable = false)
	private Instant createdAt = Instant.now();

	protected Transfer() {
	}

	public static Transfer success(Account s, Account t, BigDecimal sent, BigDecimal received, BigDecimal rate) {
		Transfer x = base(s, t, sent);
		x.amountReceived = received;
		x.exchangeRate = rate;
		x.status = TransferStatus.SUCCESS;
		return x;
	}

	public static Transfer failed(Account s, Account t, BigDecimal sent, String reason) {
		Transfer x = base(s, t, sent);
		x.status = TransferStatus.FAILED;
		x.failureReason = reason;
		return x;
	}

	private static Transfer base(Account s, Account t, BigDecimal sent) {
		Transfer x = new Transfer();
		x.sourceAccountId = s.getId();
		x.targetAccountId = t.getId();
		x.amountSent = sent;
		x.currencySent = s.getCurrency();
		x.currencyReceived = t.getCurrency();
		return x;
	}
	
	public UUID getId() {
		return id;
	}

	public UUID getSourceAccountId() {
		return sourceAccountId;
	}

	public UUID getTargetAccountId() {
		return targetAccountId;
	}

	public BigDecimal getAmountSent() {
		return amountSent;
	}

	public String getCurrencySent() {
		return currencySent;
	}

	public BigDecimal getAmountReceived() {
		return amountReceived;
	}

	public String getCurrencyReceived() {
		return currencyReceived;
	}

	public BigDecimal getExchangeRate() {
		return exchangeRate;
	}

	public TransferStatus getStatus() {
		return status;
	}

	public String getFailureReason() {
		return failureReason;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

}
