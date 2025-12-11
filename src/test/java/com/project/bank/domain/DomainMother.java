package com.project.bank.domain;

import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.AccountBo.AccountBoBuilder;
import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.bo.TransactionBo.TransactionBoBuilder;
import com.project.bank.domain.bo.UserBo;
import com.project.bank.domain.bo.UserBo.UserBoBuilder;
import com.project.bank.domain.model.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;

public class DomainMother {

	private static final DomainMother SINGLETON_INSTANCE = new DomainMother();

	private DomainMother() {}

	public static DomainMother construct() {

		return SINGLETON_INSTANCE;
	}

	public UserBoBuilder userBoBuilder() {

		return UserBo.builder()
			.withDni(UserBoTestValues.TEST_DNI)
			.withUsername(UserBoTestValues.TEST_USERNAME)
			.withPassword(UserBoTestValues.TEST_PASSWORD)
			.withEmail(UserBoTestValues.TEST_EMAIL)
			.withPhone(UserBoTestValues.TEST_PHONE)
			.withAddress(UserBoTestValues.TEST_ADDRESS)
			.withCountry(UserBoTestValues.TEST_COUNTRY);
	}

	public AccountBoBuilder accountBoBuilder() {

		return AccountBo.builder()
			.withIban(AccountBoTestValues.TEST_IBAN)
			.withDni(AccountBoTestValues.TEST_DNI)
			.withUsername(AccountBoTestValues.TEST_USERNAME)
			.withHolderName(AccountBoTestValues.TEST_HOLDERNAME)
			.withBalance(AccountBoTestValues.TEST_BALANCE)
			.withCurrency(AccountBoTestValues.TEST_CURRENCY);
	}

	public TransactionBoBuilder transactionBoBuilder() {

		return TransactionBo.builder()
			.withTransactionCode(TransactionBoTestValues.TEST_TRANSACTION_CODE)
			.withIbanSource(TransactionBoTestValues.TEST_IBAN_SOURCE)
			.withAmount(TransactionBoTestValues.TEST_AMOUNT)
			.withCurrency(TransactionBoTestValues.TEST_CURRENCY)
			.withTransactionDate(TransactionBoTestValues.TEST_TRANSACTION_DATE)
			.withDescription(TransactionBoTestValues.TEST_DESCRIPTION)
			.withTransactionType(TransactionBoTestValues.TEST_TRANSACTION_TYPE)
			.withIbanDestination(TransactionBoTestValues.TEST_IBAN_DESTINATION);
	}

	public static class UserBoTestValues {

		public static final String TEST_DNI = CommonBoTestValues.TEST_DNI;
		public static final String TEST_USERNAME = CommonBoTestValues.TEST_USERNAME;
		public static final String TEST_PASSWORD = "password123";
		public static final String TEST_EMAIL = "testuser@example.com";
		public static final String TEST_PHONE = "+34600123456";
		public static final String TEST_ADDRESS = "Fake Street 123, Madrid";
		public static final String TEST_COUNTRY = "España";
	}

	public static class AccountBoTestValues {

		public static final String TEST_IBAN = CommonBoTestValues.TEST_IBAN;
		public static final String TEST_DNI = CommonBoTestValues.TEST_DNI;
		public static final String TEST_USERNAME = CommonBoTestValues.TEST_USERNAME;
		public static final String TEST_HOLDERNAME = "TEST_HOLDER";
		public static final BigDecimal TEST_BALANCE = BigDecimal.valueOf(1000);
		public static final String TEST_CURRENCY = CommonBoTestValues.TEST_CURRENCY;
	}

	public static class TransactionBoTestValues {

		public static final String TEST_TRANSACTION_CODE = "TRF-20251204-0001";
		public static final String TEST_IBAN_SOURCE = CommonBoTestValues.TEST_IBAN;
		public static final BigDecimal TEST_AMOUNT = BigDecimal.valueOf(250.75);
		public static final String TEST_CURRENCY = CommonBoTestValues.TEST_CURRENCY;
		public static final Instant TEST_TRANSACTION_DATE = Instant.parse("2025-12-04T15:37:00Z");
		public static final String TEST_DESCRIPTION = "Monthly payroll payment";
		public static final TransactionType TEST_TRANSACTION_TYPE = TransactionType.TRANSFER;
		public static final String TEST_IBAN_DESTINATION = "ES7620770024003102575766";
	}

	private static class CommonBoTestValues {

		public static final String TEST_DNI = "12345678X";
		public static final String TEST_IBAN = "ES9121000418450200051332";
		public static final String TEST_USERNAME = "TEST_USER";
		public static final String TEST_CURRENCY = "EUR";
	}
}
