package com.project.bank.infrastructure.adapters;

import com.project.bank.domain.DomainMother.AccountBoTestValues;
import com.project.bank.domain.DomainMother.TransactionBoTestValues;
import com.project.bank.domain.DomainMother.UserBoTestValues;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto.AccountTransactionDtoBuilder;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto.AccountTransactionListDtoBuilder;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto.UserAccountDtoBuilder;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.AccountEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.AccountEntity.AccountEntityBuilder;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.TransactionEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.TransactionEntity.TransactionEntityBuilder;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserEntity.UserEntityBuilder;
import java.util.List;

public class InfrastructureMother {

	private static final InfrastructureMother SINGLETON_INSTANCE = new InfrastructureMother();

	private InfrastructureMother() {}

	public static InfrastructureMother construct() {

		return SINGLETON_INSTANCE;
	}

	public UserEntityBuilder userEntityBuilder() {

		return UserEntity.builder()
			.withId(UserBoTestValues.TEST_DNI)
			.withDni(UserBoTestValues.TEST_DNI)
			.withUsername(UserBoTestValues.TEST_USERNAME)
			.withPassword(UserBoTestValues.TEST_PASSWORD)
			.withEmail(UserBoTestValues.TEST_EMAIL)
			.withPhone(UserBoTestValues.TEST_PHONE)
			.withAddress(UserBoTestValues.TEST_ADDRESS)
			.withCountry(UserBoTestValues.TEST_COUNTRY);
	}

	public AccountEntityBuilder accountEntityBuilder() {

		return AccountEntity.builder()
			.withId(AccountBoTestValues.TEST_IBAN)
			.withIban(AccountBoTestValues.TEST_IBAN)
			.withDni(AccountBoTestValues.TEST_DNI)
			.withUsername(AccountBoTestValues.TEST_USERNAME)
			.withHolderName(AccountBoTestValues.TEST_HOLDERNAME)
			.withBalance(AccountBoTestValues.TEST_BALANCE)
			.withCurrency(AccountBoTestValues.TEST_CURRENCY);
	}

	public UserAccountDtoBuilder userAccountDtoBuilder() {

		return UserAccountDto.builder()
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

	public TransactionEntityBuilder transactionEntityBuilder() {

		return TransactionEntity.builder()
			.withTransactionCode(TransactionBoTestValues.TEST_TRANSACTION_CODE)
			.withIbanSource(TransactionBoTestValues.TEST_IBAN_SOURCE)
			.withAmount(TransactionBoTestValues.TEST_AMOUNT)
			.withCurrency(TransactionBoTestValues.TEST_CURRENCY)
			.withTransactionDate(TransactionBoTestValues.TEST_TRANSACTION_DATE)
			.withDescription(TransactionBoTestValues.TEST_DESCRIPTION)
			.withTransactionType(TransactionBoTestValues.TEST_TRANSACTION_TYPE)
			.withIbanDestination(TransactionBoTestValues.TEST_IBAN_DESTINATION);
	}

	public AccountTransactionDtoBuilder accountTransactionDtoBuilder() {

		return AccountTransactionDto.builder()
			.withTransactionCode(TransactionBoTestValues.TEST_TRANSACTION_CODE)
			.withIbanSource(TransactionBoTestValues.TEST_IBAN_SOURCE)
			.withAmount(TransactionBoTestValues.TEST_AMOUNT)
			.withCurrency(TransactionBoTestValues.TEST_CURRENCY)
			.withTransactionDate(TransactionBoTestValues.TEST_TRANSACTION_DATE)
			.withDescription(TransactionBoTestValues.TEST_DESCRIPTION)
			.withTransactionType(TransactionBoTestValues.TEST_TRANSACTION_TYPE)
			.withIbanDestination(TransactionBoTestValues.TEST_IBAN_DESTINATION);
	}

	public AccountTransactionListDtoBuilder accountTransactionListDtoBuilder() {

		return AccountTransactionListDto.builder()
			.withIban(AccountBoTestValues.TEST_IBAN)
			.withUsername(AccountBoTestValues.TEST_USERNAME)
			.withBalance(AccountBoTestValues.TEST_BALANCE)
			.withTransactions(
				List.of(this.accountTransactionDtoBuilder().build())
			);
	}
}
