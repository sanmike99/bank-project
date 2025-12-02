package com.project.bank.infrastructure.adapters.inbound.rest;

import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.application.usecases.CreateUserAccountUseCase.GetUserAccountUseCaseInput;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import jakarta.validation.Valid;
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

		createUserAccountUseCase.execute(new GetUserAccountUseCaseInput());
		return ResponseEntity.ok().body(UserAccountDto.builder().build());
	}
}
