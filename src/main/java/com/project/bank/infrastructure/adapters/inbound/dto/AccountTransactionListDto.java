package com.project.bank.infrastructure.adapters.inbound.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(setterPrefix = "with")
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountTransactionListDto {

	private String iban;
	private String userName;
	private BigDecimal balance;
	private List<AccountTransactionDto> transactions;
}
