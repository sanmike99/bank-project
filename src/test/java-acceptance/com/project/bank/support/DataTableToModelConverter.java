package com.project.bank.support;

import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto.UserAccountDtoBuilder;
import com.project.bank.support.client.DataTableFieldSetup;
import java.util.Map;

public class DataTableToModelConverter {

	private static final DataTableToModelConverter SINGLETON_INSTANCE = new DataTableToModelConverter();

	private DataTableToModelConverter() {}

	public static DataTableToModelConverter to() {

		return SINGLETON_INSTANCE;
	}

	public static class BankErrorFieldNames {

		public static final String CODE_FIELD_NAME = "code";
		public static final String MESSAGE_FIELD_NAME = "message";
		public static final String FIELD_FIELD_NAME = "field";
		public static final String VALUE_FIELD_NAME = "value";
	}

	public static class UserFieldNames {

		public static final String DNI_FIELD_NAME = "dni";
		public static final String USERNAME_FIELD_NAME = "username";
		public static final String PASSWORD_FIELD_NAME = "password";
		public static final String EMAIL_FIELD_NAME = "email";
		public static final String PHONE_FIELD_NAME = "phone";
		public static final String ADDRESS_FIELD_NAME = "address";
		public static final String COUNTRY_FIELD_NAME = "country";
	}

	public static class AccountFieldNames {

		public static final String IBAN_FIELD_NAME = "iban";
		public static final String DNI_FIELD_NAME = "dni";
		public static final String USERNAME_FIELD_NAME = "username";
		public static final String HOLDERNAME_FIELD_NAME = "holderName";
		public static final String BALANCE_FIELD_NAME = "balance";
		public static final String CURRENCY_FIELD_NAME = "currency";
	}

	public UserAccountDto userAccountDtoFrom(final Map<String, String> row) {

		final UserAccountDtoBuilder userAccountDtoBuilder = UserAccountDto.builder();

		DataTableFieldSetup.of(row, UserFieldNames.DNI_FIELD_NAME, userAccountDtoBuilder::withDni);
		DataTableFieldSetup.of(row, UserFieldNames.USERNAME_FIELD_NAME, userAccountDtoBuilder::withUsername);
		DataTableFieldSetup.of(row, UserFieldNames.PASSWORD_FIELD_NAME, userAccountDtoBuilder::withPassword);
		DataTableFieldSetup.of(row, UserFieldNames.EMAIL_FIELD_NAME, userAccountDtoBuilder::withEmail);
		DataTableFieldSetup.of(row, UserFieldNames.PHONE_FIELD_NAME, userAccountDtoBuilder::withPhone);
		DataTableFieldSetup.of(row, UserFieldNames.ADDRESS_FIELD_NAME, userAccountDtoBuilder::withAddress);
		DataTableFieldSetup.of(row, UserFieldNames.COUNTRY_FIELD_NAME, userAccountDtoBuilder::withCountry);
		DataTableFieldSetup.of(row, AccountFieldNames.IBAN_FIELD_NAME, userAccountDtoBuilder::withIban);
		DataTableFieldSetup.of(row, AccountFieldNames.HOLDERNAME_FIELD_NAME, userAccountDtoBuilder::withHolderName);
		DataTableFieldSetup.ofBigDecimal(row, AccountFieldNames.BALANCE_FIELD_NAME, userAccountDtoBuilder::withBalance);
		DataTableFieldSetup.of(row, AccountFieldNames.CURRENCY_FIELD_NAME, userAccountDtoBuilder::withCurrency);

		return userAccountDtoBuilder.build();
	}
}
