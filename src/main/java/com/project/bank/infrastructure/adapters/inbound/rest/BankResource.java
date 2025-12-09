package com.project.bank.infrastructure.adapters.inbound.rest;

import com.project.bank.application.usecases.CreateAccountTransactionUseCase;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput;
import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseOutput;
import com.project.bank.infrastructure.adapters.inbound.api.BankResourceApi;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.infrastructure.adapters.inbound.validators.MandatoryValidationRules;
import com.project.bank.infrastructure.adapters.inbound.validators.Validator;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/bank")
public class BankResource implements BankResourceApi {

	private final CreateUserAccountUseCase createUserAccountUseCase;
	private final CreateAccountTransactionUseCase createAccountTransactionUseCase;
	private final GetAccountTransactionUseCase getAccountTransactionUseCase;

	public BankResource(final CreateUserAccountUseCase createUserAccountUseCase,
						final CreateAccountTransactionUseCase createAccountTransactionUseCase,
						final GetAccountTransactionUseCase getAccountTransactionUseCase) {

		this.createUserAccountUseCase = createUserAccountUseCase;
		this.createAccountTransactionUseCase = createAccountTransactionUseCase;
		this.getAccountTransactionUseCase = getAccountTransactionUseCase;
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

		CreateUserAccountUseCaseInput input = DtoConverters.to().createUserAccountUseCaseInputFrom(newUserAccountDto);
		CreateUserAccountUseCaseOutput output = createUserAccountUseCase.execute(input).join();
		return DtoConverters.to().userAccountDtoFrom(output);
	}

	@Override
	@PostMapping(
		path = "/transactions",
		produces = {"application/json"},
		consumes = {"application/json"})
	@ResponseStatus(HttpStatus.CREATED)
	public AccountTransactionDto createAccountTransaction(
		@Valid @RequestBody final AccountTransactionDto newAccountTransactionDto) {

		Validator.of(newAccountTransactionDto)
			.withRules(MandatoryValidationRules.getAccountTransactionDtoMandatoryRules())
			.validate().throwExceptions();

		CreateAccountTransactionUseCaseInput input = DtoConverters.to()
			.createAccountTransactionUseCaseInputFrom(newAccountTransactionDto);
		CreateAccountTransactionUseCaseOutput output = createAccountTransactionUseCase.execute(input).join();
		return DtoConverters.to().accountTransactionDtoFrom(output);
	}

	@Override
	@GetMapping(
		path = "/accounts/{accountIban}",
		produces = {"application/json"})
	@ResponseStatus(HttpStatus.OK)
	public AccountTransactionListDto getAccountTransactionList(@PathVariable final String accountIban) {

		GetAccountTransactionUseCaseOutput output = getAccountTransactionUseCase.execute(
			GetAccountTransactionUseCaseInput.builder().withIban(accountIban).build()
		).join();

		return DtoConverters.to().accountTransactionListDtoFrom(output);
	}
}
