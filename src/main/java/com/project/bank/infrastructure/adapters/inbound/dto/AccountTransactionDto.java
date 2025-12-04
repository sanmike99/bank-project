package com.project.bank.infrastructure.adapters.inbound.dto;

import com.project.bank.domain.model.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;

public class AccountTransactionDto {

	private String transactionCode;
	private String ibanSource;
	private BigDecimal amount;
	private String currency;
	private Instant transactionDate;
	private String description;
	private TransactionType transactionType;
	private String ibanDestination;
}
