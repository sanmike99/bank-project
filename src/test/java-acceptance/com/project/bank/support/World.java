package com.project.bank.support;

import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorResponse;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import io.cucumber.spring.ScenarioScope;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Getter
@Setter
@ScenarioScope
@Component
public class World {

	private HttpStatusCode statusCode;
	private String validationExceptions;
	private BankErrorResponse bankErrorResponse;

	// Application world fields
	private UserAccountDto userAccountDtoRequest;
	private ResponseEntity<UserAccountDto> userAccountDtoResponseEntity;

	private AccountTransactionDto accountTransactionDtoRequest;
	private ResponseEntity<AccountTransactionDto> accountTransactionDtoResponseEntity;

	private String ibanAccount;
	private ResponseEntity<AccountTransactionListDto> accountTransactionListDtoResponseEntity;
}
