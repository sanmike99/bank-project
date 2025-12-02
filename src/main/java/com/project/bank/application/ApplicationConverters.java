package com.project.bank.application;

import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.domain.bo.UserAccountBo;

public class ApplicationConverters {

	private static final ApplicationConverters SINGLETON_INSTANCE = new ApplicationConverters();

	private ApplicationConverters() {}

	public static ApplicationConverters to() {

		return SINGLETON_INSTANCE;
	}

	public UserAccountBo UserAccountBoFrom(CreateUserAccountUseCaseInput input) {

		return UserAccountBo.builder()
			.withId(input.username())
			.withUsername(input.username())
			.withPassword(input.password())
			.withHolderName(input.holderName())
			.withIban(input.iban())
			.withBalance(input.balance())
			.withEmail(input.email())
			.withPhone(input.phone())
			.withAddress(input.address())
			.withCountry(input.country())
			.build();
	}

	public CreateUserAccountUseCaseOutput CreateUserAccountUseCaseOutputFrom(UserAccountBo userAccountBo) {

		return CreateUserAccountUseCaseOutput.builder()
			.withUsername(userAccountBo.getUsername())
			.withPassword(userAccountBo.getPassword())
			.withHolderName(userAccountBo.getHolderName())
			.withIban(userAccountBo.getIban())
			.withBalance(userAccountBo.getBalance())
			.withEmail(userAccountBo.getEmail())
			.withPhone(userAccountBo.getPhone())
			.withAddress(userAccountBo.getAddress())
			.withCountry(userAccountBo.getCountry()).build();
	}
}
