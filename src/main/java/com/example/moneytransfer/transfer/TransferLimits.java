package com.example.moneytransfer.transfer;

import java.math.BigDecimal;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotNull;

@Validated
@ConfigurationProperties(prefix = "transfer.limits")
public record TransferLimits(
        @DefaultValue("1000") @NotNull BigDecimal single,
        @DefaultValue("2500") @NotNull BigDecimal daily,
        @DefaultValue("500") @NotNull BigDecimal crossCurrency) {
}