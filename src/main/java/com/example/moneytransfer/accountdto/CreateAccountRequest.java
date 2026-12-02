package com.example.moneytransfer.accountdto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateAccountRequest(@NotBlank @Pattern(regexp = "[A-Z]{3}") String currency,
		@PositiveOrZero @Digits(integer = 15, fraction = 2) BigDecimal openingBalance) {

}
