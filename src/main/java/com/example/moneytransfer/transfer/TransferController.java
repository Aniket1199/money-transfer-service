package com.example.moneytransfer.transfer;

import com.example.moneytransfer.transfer.transferdto.TransferRequest;
import com.example.moneytransfer.transfer.transferdto.TransferResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;



import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
	private  TransferService transfers;


	public TransferController(TransferService transfers) {

	    this.transfers = transfers;
	}


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransferResponse transfer(@Valid @RequestBody TransferRequest r) {
        return TransferResponse.from(transfers.transfer(r));
    }
}
		
