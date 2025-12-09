package com.project.bank.application;

import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput.CreateAccountTransactionUseCaseOutputBuilder;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.bo.TransactionBo.TransactionBoBuilder;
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
			.withHolderName(accountBo.getHolderName())
			.withBalance(accountBo.getBalance())
			.withCurrency(accountBo.getCurrency())
			.build();
	}

	public TransactionBoBuilder transactionBoBuilderFrom(final CreateAccountTransactionUseCaseInput input) {

		return TransactionBo.builder()
			.withTransactionCode(input.transactionCode())
			.withIbanSource(input.ibanSource())
			.withAmount(input.amount())
			.withCurrency(input.currency())
			.withTransactionDate(input.transactionDate())
			.withDescription(input.description())
			.withTransactionType(input.transactionType())
			.withIbanDestination(input.ibanDestination());
	}

	public CreateAccountTransactionUseCaseOutputBuilder createAccountTransactionUseCaseOutputBuilderFrom(
		final AccountBo accountBo, final TransactionBo transactionBo) {

		return CreateAccountTransactionUseCaseOutput.builder()
			.withTransactionCode(transactionBo.getTransactionCode())
			.withIbanSource(accountBo.getIban())
			.withAmount(accountBo.getBalance())
			.withCurrency(transactionBo.getCurrency())
			.withTransactionDate(transactionBo.getTransactionDate())
			.withDescription(transactionBo.getDescription())
			.withTransactionType(transactionBo.getTransactionType())
			.withIbanDestination(transactionBo.getIbanDestination());
	}
}
