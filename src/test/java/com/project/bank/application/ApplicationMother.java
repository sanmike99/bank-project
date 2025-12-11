package com.project.bank.application;

import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput.CreateAccountTransactionUseCaseInputBuilder;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput.CreateAccountTransactionUseCaseOutputBuilder;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput.CreateUserAccountUseCaseInputBuilder;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput.CreateUserAccountUseCaseOutputBuilder;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseInput.GetAccountTransactionUseCaseInputBuilder;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseOutput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseOutput.GetAccountTransactionUseCaseOutputBuilder;
import com.project.bank.domain.DomainMother;
import com.project.bank.domain.DomainMother.AccountBoTestValues;
import com.project.bank.domain.DomainMother.TransactionBoTestValues;
import com.project.bank.domain.DomainMother.UserBoTestValues;
import java.util.List;

public class ApplicationMother {

	private static final ApplicationMother SINGLETON_INSTANCE = new ApplicationMother();

	private ApplicationMother() {}

	public static ApplicationMother construct() {

		return SINGLETON_INSTANCE;
	}

	public CreateUserAccountUseCaseOutputBuilder createUserAccountUseCaseOutputBuilder() {

		return CreateUserAccountUseCaseOutput.builder()
			.withDni(UserBoTestValues.TEST_DNI)
			.withUsername(UserBoTestValues.TEST_USERNAME)
			.withPassword(UserBoTestValues.TEST_PASSWORD)
			.withEmail(UserBoTestValues.TEST_EMAIL)
			.withPhone(UserBoTestValues.TEST_PHONE)
			.withAddress(UserBoTestValues.TEST_ADDRESS)
			.withCountry(UserBoTestValues.TEST_COUNTRY)
			.withIban(AccountBoTestValues.TEST_IBAN)
			.withHolderName(AccountBoTestValues.TEST_HOLDERNAME)
			.withBalance(AccountBoTestValues.TEST_BALANCE)
			.withCurrency(AccountBoTestValues.TEST_CURRENCY);
	}

	public CreateUserAccountUseCaseInputBuilder createUserAccountUseCaseInputBuilder() {

		return CreateUserAccountUseCaseInput.builder()
			.withDni(UserBoTestValues.TEST_DNI)
			.withUsername(UserBoTestValues.TEST_USERNAME)
			.withPassword(UserBoTestValues.TEST_PASSWORD)
			.withEmail(UserBoTestValues.TEST_EMAIL)
			.withPhone(UserBoTestValues.TEST_PHONE)
			.withAddress(UserBoTestValues.TEST_ADDRESS)
			.withCountry(UserBoTestValues.TEST_COUNTRY)
			.withIban(AccountBoTestValues.TEST_IBAN)
			.withHolderName(AccountBoTestValues.TEST_HOLDERNAME)
			.withBalance(AccountBoTestValues.TEST_BALANCE)
			.withCurrency(AccountBoTestValues.TEST_CURRENCY);
	}

	public CreateAccountTransactionUseCaseInputBuilder createAccountTransactionUseCaseInputBuilder() {

		return CreateAccountTransactionUseCaseInput.builder()
			.withTransactionCode(TransactionBoTestValues.TEST_TRANSACTION_CODE)
			.withIbanSource(TransactionBoTestValues.TEST_IBAN_SOURCE)
			.withAmount(TransactionBoTestValues.TEST_AMOUNT)
			.withCurrency(TransactionBoTestValues.TEST_CURRENCY)
			.withTransactionDate(TransactionBoTestValues.TEST_TRANSACTION_DATE)
			.withDescription(TransactionBoTestValues.TEST_DESCRIPTION)
			.withTransactionType(TransactionBoTestValues.TEST_TRANSACTION_TYPE)
			.withIbanDestination(TransactionBoTestValues.TEST_IBAN_DESTINATION);
	}

	public GetAccountTransactionUseCaseInputBuilder getAccountTransactionUseCaseInputBuilder() {

		return GetAccountTransactionUseCaseInput.builder().withIban(AccountBoTestValues.TEST_IBAN);
	}

	public CreateAccountTransactionUseCaseOutputBuilder createAccountTransactionUseCaseOutputBuilder() {

		return CreateAccountTransactionUseCaseOutput.builder()
			.withTransactionCode(TransactionBoTestValues.TEST_TRANSACTION_CODE)
			.withIbanSource(TransactionBoTestValues.TEST_IBAN_SOURCE)
			.withAmount(TransactionBoTestValues.TEST_AMOUNT)
			.withCurrency(TransactionBoTestValues.TEST_CURRENCY)
			.withTransactionDate(TransactionBoTestValues.TEST_TRANSACTION_DATE)
			.withDescription(TransactionBoTestValues.TEST_DESCRIPTION)
			.withTransactionType(TransactionBoTestValues.TEST_TRANSACTION_TYPE)
			.withIbanDestination(TransactionBoTestValues.TEST_IBAN_DESTINATION);
	}

	public GetAccountTransactionUseCaseOutputBuilder getAccountTransactionUseCaseOutputBuilder() {

		return GetAccountTransactionUseCaseOutput.builder()
			.withIban(AccountBoTestValues.TEST_IBAN)
			.withUsername(AccountBoTestValues.TEST_USERNAME)
			.withBalance(AccountBoTestValues.TEST_BALANCE)
			.withTransactions(
				List.of(DomainMother.construct().transactionBoBuilder().build())
			);
	}
}
