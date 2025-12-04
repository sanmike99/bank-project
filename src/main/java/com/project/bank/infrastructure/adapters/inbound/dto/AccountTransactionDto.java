package com.project.bank.infrastructure.adapters.inbound.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.project.bank.domain.model.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(setterPrefix = "with")
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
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
