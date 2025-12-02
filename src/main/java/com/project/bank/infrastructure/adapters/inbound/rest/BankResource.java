package com.project.bank.infrastructure.adapters.inbound.rest;

import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.infrastructure.adapters.inbound.validators.MandatoryValidationRules;
import com.project.bank.infrastructure.adapters.inbound.validators.Validator;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/bank")
public class BankResource {

	private final CreateUserAccountUseCase createUserAccountUseCase;

	public BankResource(final CreateUserAccountUseCase createUserAccountUseCase) {

		this.createUserAccountUseCase = createUserAccountUseCase;
	}

	@PostMapping()
	public ResponseEntity<UserAccountDto> createUserAccount(@Valid @RequestBody UserAccountDto newUserAccountDto) {

		Validator.of(newUserAccountDto)
			.withRules(MandatoryValidationRules.getUserAccountDtoMandatoryRules())
			.validate().throwExceptions();

		CreateUserAccountUseCaseInput input = DtoConverters.to().CreateUserAccountUseCaseInputFrom(newUserAccountDto);
		CreateUserAccountUseCaseOutput output = createUserAccountUseCase.execute(input).join();
		return ResponseEntity.status(HttpStatus.CREATED)
			.body(DtoConverters.to().UserAccountDtoFrom(output));
	}
}
