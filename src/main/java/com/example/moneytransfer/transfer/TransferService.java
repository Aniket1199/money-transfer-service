package com.example.moneytransfer.transfer;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.moneytransfer.account.Account;
import com.example.moneytransfer.account.AccountRepository;
import com.example.moneytransfer.common.ApiException;
import com.example.moneytransfer.common.BadRequestException;
import com.example.moneytransfer.common.NotFoundException;
import com.example.moneytransfer.transfer.exchange.ExchangeRateClient;
import com.example.moneytransfer.transfer.transferdto.TransferRequest;

@Service
public class TransferService {
	public TransferService(AccountRepository accounts, TransferRepository transfers, ExchangeRateClient exchange,
			TransferExecutor executor) {
		this.accounts = accounts;
		this.transfers = transfers;
		this.exchange = exchange;
		this.executor = executor;
	}

	private final AccountRepository accounts;
	private final TransferRepository transfers;
	private final ExchangeRateClient exchange;
	private final TransferExecutor executor;
	// constructor injection for all four

	// intentionally NOT @Transactional
	public Transfer transfer(TransferRequest req) {
		if (req.sourceAccountId().equals(req.targetAccountId()))
			throw new BadRequestException("Source and target accounts must be different");
		Account source = accounts.findById(req.sourceAccountId())
				.orElseThrow(() -> new NotFoundException("Source account not found"));
		Account target = accounts.findById(req.targetAccountId())
				.orElseThrow(() -> new NotFoundException("Target account not found"));
		try {
			BigDecimal rate = source.getCurrency().equals(target.getCurrency()) ? null
					: exchange.getRate(source.getCurrency(), target.getCurrency());
			return executor.execute(source.getId(), target.getId(), req.amount(), rate);
		} catch (ApiException e) {
			transfers.save(Transfer.failed(source, target, req.amount(), e.getMessage()));
			throw e;
		}
	}

	@Transactional(readOnly = true)
	public List<Transfer> history(UUID accountId) {
		if (!accounts.existsById(accountId))
			throw new NotFoundException("Account not found");
		return transfers.findHistory(accountId, TransferStatus.SUCCESS);
	}

}
