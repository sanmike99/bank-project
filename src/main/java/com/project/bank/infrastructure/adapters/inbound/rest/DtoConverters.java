package com.project.bank.infrastructure.adapters.inbound.rest;

import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;

public class DtoConverters {

	private static final DtoConverters SINGLETON_INSTANCE = new DtoConverters();

	private DtoConverters() {}

	public static DtoConverters to() {

		return SINGLETON_INSTANCE;
	}

	public CreateUserAccountUseCaseInput CreateUserAccountUseCaseInputFrom(UserAccountDto userAccountDto) {

		return CreateUserAccountUseCaseInput.builder()
			.withDni(userAccountDto.getDni())
			.withUsername(userAccountDto.getUsername())
			.withPassword(userAccountDto.getPassword())
			.withEmail(userAccountDto.getEmail())
			.withPhone(userAccountDto.getPhone())
			.withAddress(userAccountDto.getAddress())
			.withCountry(userAccountDto.getCountry())
			.withIban(userAccountDto.getIban())
			.withHolderName(userAccountDto.getHolderName())
			.withBalance(userAccountDto.getBalance())
			.withCurrency(userAccountDto.getCurrency())
			.build();
	}

	public UserAccountDto UserAccountDtoFrom(CreateUserAccountUseCaseOutput output) {

		return UserAccountDto.builder()
			.withDni(output.dni())
			.withUsername(output.username())
			.withPassword(output.password())
			.withEmail(output.email())
			.withPhone(output.phone())
			.withAddress(output.address())
			.withCountry(output.country())
			.withIban(output.iban())
			.withHolderName(output.holderName())
			.withBalance(output.balance())
			.withCurrency(output.currency())
			.build();
	}
}
