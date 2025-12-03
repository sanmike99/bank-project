package com.project.bank.infrastructure.adapters.inbound.rest;

import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.infrastructure.adapters.inbound.api.BankResourceApi;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.infrastructure.adapters.inbound.validators.MandatoryValidationRules;
import com.project.bank.infrastructure.adapters.inbound.validators.Validator;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/bank")
public class BankResource implements BankResourceApi {

	private final CreateUserAccountUseCase createUserAccountUseCase;

	public BankResource(final CreateUserAccountUseCase createUserAccountUseCase) {

		this.createUserAccountUseCase = createUserAccountUseCase;
	}

	@Override
	@PostMapping(
		path = "/accounts",
		produces = {"application/json"},
		consumes = {"application/json"})
	@ResponseStatus(HttpStatus.CREATED)
	public UserAccountDto createUserAccount(@Valid @RequestBody final UserAccountDto newUserAccountDto) {

		Validator.of(newUserAccountDto)
			.withRules(MandatoryValidationRules.getUserAccountDtoMandatoryRules())
			.validate().throwExceptions();

		CreateUserAccountUseCaseInput input = DtoConverters.to().CreateUserAccountUseCaseInputFrom(newUserAccountDto);
		CreateUserAccountUseCaseOutput output = createUserAccountUseCase.execute(input).join();
		return DtoConverters.to().UserAccountDtoFrom(output);
	}

	@Override
	@PostMapping(
		path = "/transactions",
		produces = {"application/json"},
		consumes = {"application/json"})
	@ResponseStatus(HttpStatus.CREATED)
	public AccountTransactionDto createAccountTransaction(
		@Valid @RequestBody final AccountTransactionDto newAccountTransactionDto) {

		return null;
	}
}
