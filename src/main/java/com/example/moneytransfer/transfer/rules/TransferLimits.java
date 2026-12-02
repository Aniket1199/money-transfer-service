package com.example.moneytransfer.transfer.rules;

import java.math.BigDecimal;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "transfer.limits")
public record TransferLimits(BigDecimal single, BigDecimal daily, BigDecimal crossCurrency){

}
