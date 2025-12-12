package com.project.bank.support.client;

import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Component
@FeignClient(name = "BankApi", qualifiers = "BankApi",
	url = "http://localhost:8080", configuration = {ApiConfig.class})
public interface BankApiClient {

	@PostMapping(value = "/v1/bank/accounts")
	ResponseEntity<UserAccountDto> createUserAccount(
		@RequestBody UserAccountDto newUserAccountDto
	);

	@PostMapping(value = "/v1/bank/transactions")
	ResponseEntity<AccountTransactionDto> createAccountTransaction(
		@RequestBody AccountTransactionDto newAccountTransactionDto
	);

	@GetMapping(value = "/v1/bank/accounts/{accountIban}")
	ResponseEntity<AccountTransactionListDto> getAccountTransactionList(
		@PathVariable String accountIban
	);
}
