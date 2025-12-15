package com.project.bank.infrastructure.adapters.inbound.rest;

import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseOutput;
import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import java.util.List;

public class DtoConverters {

	private static final DtoConverters SINGLETON_INSTANCE = new DtoConverters();

	private DtoConverters() {}

	public static DtoConverters to() {

		return SINGLETON_INSTANCE;
	}

	public CreateUserAccountUseCaseInput createUserAccountUseCaseInputFrom(UserAccountDto userAccountDto) {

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

	public UserAccountDto userAccountDtoFrom(CreateUserAccountUseCaseOutput output) {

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

	public CreateAccountTransactionUseCaseInput createAccountTransactionUseCaseInputFrom(
		AccountTransactionDto accountTransactionDto) {

		return CreateAccountTransactionUseCaseInput.builder()
			.withTransactionCode(accountTransactionDto.getTransactionCode())
			.withIbanSource(accountTransactionDto.getIbanSource())
			.withAmount(accountTransactionDto.getAmount())
			.withCurrency(accountTransactionDto.getCurrency())
			.withTransactionDate(accountTransactionDto.getTransactionDate())
			.withDescription(accountTransactionDto.getDescription())
			.withTransactionType(accountTransactionDto.getTransactionType())
			.withIbanDestination(accountTransactionDto.getIbanDestination())
			.build();
	}

	public AccountTransactionDto accountTransactionDtoFrom(
		CreateAccountTransactionUseCaseOutput output) {

		return AccountTransactionDto.builder()
			.withTransactionCode(output.transactionCode())
			.withIbanSource(output.ibanSource())
			.withAmount(output.amount())
			.withCurrency(output.currency())
			.withTransactionDate(output.transactionDate())
			.withDescription(output.description())
			.withTransactionType(output.transactionType())
			.withIbanDestination(output.ibanDestination())
			.build();
	}

	public AccountTransactionListDto accountTransactionListDtoFrom(GetAccountTransactionUseCaseOutput output) {

		return AccountTransactionListDto.builder()
			.withIban(output.iban())
			.withUsername(output.username())
			.withBalance(output.balance())
			.withTransactions(
				this.toAccountTransactionDtoList(output.transactions())
			)
			.build();
	}

	private List<AccountTransactionDto> toAccountTransactionDtoList(List<TransactionBo> transactionBos) {

		return transactionBos.stream().map(
			transaction -> AccountTransactionDto.builder()
				.withTransactionCode(transaction.getTransactionCode())
				.withIbanSource(transaction.getIbanSource())
				.withAmount(transaction.getAmount())
				.withCurrency(transaction.getCurrency())
				.withTransactionDate(transaction.getTransactionDate())
				.withDescription(transaction.getDescription())
				.withTransactionType(transaction.getTransactionType())
				.withIbanDestination(transaction.getIbanDestination())
				.build()
		).toList();
	}
}
