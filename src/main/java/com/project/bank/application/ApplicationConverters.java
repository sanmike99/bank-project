package com.project.bank.application;

import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.UserBo;

public class ApplicationConverters {

	private static final ApplicationConverters SINGLETON_INSTANCE = new ApplicationConverters();

	private ApplicationConverters() {}

	public static ApplicationConverters to() {

		return SINGLETON_INSTANCE;
	}

	public AccountBo accountBoFrom(CreateUserAccountUseCaseInput input) {

		return AccountBo.builder()
			.withIban(input.iban())
			.withDni(input.dni())
			.withUsername(input.username())
			.withHolderName(input.holderName())
			.withBalance(input.balance())
			.withCurrency(input.currency())
			.build();
	}

	public UserBo userBoFrom(CreateUserAccountUseCaseInput input) {

		return UserBo.builder()
			.withDni(input.dni())
			.withUsername(input.username())
			.withPassword(input.password())
			.withEmail(input.email())
			.withPhone(input.phone())
			.withAddress(input.address())
			.withCountry(input.country())
			.build();
	}

	public CreateUserAccountUseCaseOutput CreateUserAccountUseCaseOutputFrom(UserBo userBo, AccountBo accountBo) {

		return CreateUserAccountUseCaseOutput.builder()
			.withDni(userBo.getDni())
			.withUsername(userBo.getUsername())
			.withPassword(userBo.getPassword())
			.withEmail(userBo.getEmail())
			.withPhone(userBo.getPhone())
			.withAddress(userBo.getAddress())
			.withCountry(userBo.getCountry())
			.withIban(accountBo.getIban())
			.withUsername(accountBo.getUsername())
			.withHolderName(accountBo.getHolderName())
			.withBalance(accountBo.getBalance())
			.build();
	}
}
