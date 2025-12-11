package com.project.bank.infrastructure.adapters.inbound.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.project.bank.domain.model.TransactionType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(setterPrefix = "with")
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "AccountTransactionDto",
	description = "Defines the structure and format of a account transaction data. This structure "
		+ "is compound by account data and transaction data. This structure has mandatory fields such as "
		+ "transactionCode, ibanSource, amount, transactionDate and transactionType.")
public class AccountTransactionDto {

	@Schema(name = "transactionCode", description = "The transaction code. Must be not null, not empty and unique.",
		example = "TRF-20251204-0001")
	private String transactionCode;

	@Schema(name = "ibanSource", description = "The source iban account. Must be not null, not empty and unique.", example = "ES9121000418450200051332")
	private String ibanSource;

	@Schema(name = "amount", description = "The amount of the transaction. "
		+ "Must be not null, not empty and greater than 0.", example = "15")
	private BigDecimal amount;

	@Schema(name = "currency", description = "The currency of the transaction.", example = "EUR")
	private String currency;

	@Schema(name = "transactionDate", description = "The date of the transaction was made. Must be "
		+ "not null and not empty.", example = "2025-12-04T15:37:00Z")
	private Instant transactionDate;

	@Schema(name = "description", description = "The description of the transaction", example = "Monthly payroll payment")
	private String description;

	@Schema(name = "transactionType", description = "The transaction type. Must be not null, not empty "
		+ "and match with DEPOSIT, WITHDRAW, TRANSFER or PAYMENT", example = "TRANSFER")
	private TransactionType transactionType;

	@Schema(name = "ibanDestination", description = "The destination iban account. Must be unique and not null or "
		+ "empty depending on the transactionType.", example = "ES7620770024003102575766")
	private String ibanDestination;
}
