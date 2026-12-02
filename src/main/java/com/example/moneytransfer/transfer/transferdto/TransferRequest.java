package com.example.moneytransfer.transfer.transferdto;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

public record TransferRequest(@NotNull UUID sourceAccountId, @NotNull UUID targetAccountId,
		@NotNull @DecimalMin(value = "0.00", inclusive = false) 
		@Digits(integer = 15, fraction = 2) BigDecimal amount) {
}
