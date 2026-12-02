package com.example.moneytransfer.account;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.moneytransfer.accountdto.AccountResponse;
import com.example.moneytransfer.transfer.TransferService;
import com.example.moneytransfer.transfer.transferdto.TransferResponse;


@RestController 
@RequestMapping("/api/accounts")
public class AccountController {
	
	private final AccountService accounts;
	private final TransferService transfers;
	
	public AccountController(AccountService accounts, TransferService transfers) {
		super();
		this.accounts = accounts;
		this.transfers = transfers;
	}

	
	@GetMapping("/{id}")
	public AccountResponse get(@PathVariable UUID id) {
		return AccountResponse.from(accounts.get(id));
	}

	@GetMapping("/{id}/transfers")
	public List<TransferResponse> history(@PathVariable UUID id) {
		return transfers.history(id).stream().map(TransferResponse::from).toList();
	}

}
