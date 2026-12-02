package com.example.moneytransfer.transfer.transferdto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.example.moneytransfer.transfer.Transfer;
import com.example.moneytransfer.transfer.TransferStatus;

public record TransferResponse(UUID id, UUID sourceAccountId, UUID targetAccountId, BigDecimal amountSent,
		String currencySent, BigDecimal amountReceived, String currencyReceived, BigDecimal exchangeRate,
		TransferStatus status, String failureReason, Instant createdAt) {
	public static TransferResponse from(Transfer t) {
		return new TransferResponse(t.getId(), t.getSourceAccountId(), t.getTargetAccountId(), t.getAmountSent(),
				t.getCurrencySent(), t.getAmountReceived(), t.getCurrencyReceived(), t.getExchangeRate(), t.getStatus(),
				t.getFailureReason(), t.getCreatedAt());
	}
}
