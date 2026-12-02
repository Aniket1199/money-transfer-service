package com.example.moneytransfer.transfer.exchange;

import java.math.BigDecimal;
import java.util.Map;

public record Rates(Map<String, BigDecimal> rates)  {

}
