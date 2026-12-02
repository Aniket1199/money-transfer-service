package com.example.moneytransfer.transfer.rules;

public interface TransferRule {
	String name();
    boolean isViolated(TransferContext ctx);
}
