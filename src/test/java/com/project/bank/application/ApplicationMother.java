package com.project.bank.application;

import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput.CreateUserAccountUseCaseOutputBuilder;
import com.project.bank.domain.DomainMother.AccountBoTestValues;
import com.project.bank.domain.DomainMother.UserBoTestValues;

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
}
