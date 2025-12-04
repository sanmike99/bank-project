package com.project.bank.domain;

import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.AccountBo.AccountBoBuilder;
import com.project.bank.domain.bo.UserBo;
import com.project.bank.domain.bo.UserBo.UserBoBuilder;
import java.math.BigDecimal;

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

	public static class UserBoTestValues {

		public static final String TEST_DNI = "12345678X";
		public static final String TEST_USERNAME = "testuser";
		public static final String TEST_PASSWORD = "password123";
		public static final String TEST_EMAIL = "testuser@example.com";
		public static final String TEST_PHONE = "+34600123456";
		public static final String TEST_ADDRESS = "Calle Falsa 123, Madrid";
		public static final String TEST_COUNTRY = "España";
	}

	public static class AccountBoTestValues {

		public static final String TEST_IBAN = "ES7620770024003102575766";
		public static final String TEST_DNI = "12345678X";
		public static final String TEST_USERNAME = "TEST_USER";
		public static final String TEST_HOLDERNAME = "TEST_HOLDER";
		public static final BigDecimal TEST_BALANCE = BigDecimal.valueOf(1000);
		public static final String TEST_CURRENCY = "EUR";
	}
}
