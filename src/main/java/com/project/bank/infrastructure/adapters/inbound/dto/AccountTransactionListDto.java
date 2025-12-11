package com.project.bank.infrastructure.adapters.inbound.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(setterPrefix = "with")
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "AccountTransactionListDto",
	description = "Defines the structure and format of a account transaction list data. This structure "
		+ "is compound by account data and transaction list data. This structure is used as a response and has not "
		+ "null or empty such as iban, userName, balance. The transaction list data might be empty.")
public class AccountTransactionListDto {

	@Schema(name = "iban", description = "The user's iban account from which to obtain the list of transactions."
		+ " Must be not null, not empty and unique.", example = "ES9121000418450200051332")
	private String iban;

	@Schema(name = "userName", description = "The user name account.", example = "USER123")
	private String userName;

	@Schema(name = "balance", description = "The user account balance. Must be not null, not empty "
		+ "and greater or equal than 0", example = "1000")
	private BigDecimal balance;

	@Schema(name = "transactions", description = "The resulting transaction list.")
	private List<AccountTransactionDto> transactions;
}
