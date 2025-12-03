package com.project.bank.application;

import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.domain.bo.AccountBo;

public class ApplicationConverters {

	private static final ApplicationConverters SINGLETON_INSTANCE = new ApplicationConverters();

	private ApplicationConverters() {}

	public static ApplicationConverters to() {

		return SINGLETON_INSTANCE;
	}

	public AccountBo UserAccountBoFrom(CreateUserAccountUseCaseInput input) {

		return AccountBo.builder()
			.withIban(input.iban())
			.withUsername(input.username())
			.withHolderName(input.holderName())
			.withBalance(input.balance())
			.build();
	}

	public CreateUserAccountUseCaseOutput CreateUserAccountUseCaseOutputFrom(AccountBo accountBo) {

		return CreateUserAccountUseCaseOutput.builder()
			.withIban(accountBo.getIban())
			.withUsername(accountBo.getUsername())
			.withHolderName(accountBo.getHolderName())
			.withBalance(accountBo.getBalance())
			.build();
	}
}
