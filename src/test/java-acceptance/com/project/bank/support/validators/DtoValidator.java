package com.project.bank.support.validators;

import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorInstance;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.support.DataTableToModelConverter.AccountFieldNames;
import com.project.bank.support.DataTableToModelConverter.BankErrorFieldNames;
import com.project.bank.support.DataTableToModelConverter.UserFieldNames;
import com.project.bank.support.client.DataTableFieldSetup;
import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;
import org.junit.jupiter.api.Assertions;

public class DtoValidator {

	private static final DtoValidator SINGLETON_INSTANCE = new DtoValidator();

	private DtoValidator() {}

	public static DtoValidator to() {

		return SINGLETON_INSTANCE;
	}

	private void validateField(final Map<String, String> row, String fieldName, String fieldValue) {

		if (Objects.nonNull(row.get(fieldName))) {
			Assertions.assertEquals(DataTableFieldSetup.replaceTags(row.get(fieldName)),
				fieldValue);
		}
	}

	private void validateBigDecimalField(final Map<String, String> row, String fieldName, BigDecimal fieldValue) {

		if (Objects.nonNull(row.get(fieldName))) {

			BigDecimal rowExpected = new BigDecimal(row.get(fieldName));
			Assertions.assertEquals(rowExpected, fieldValue);
		}
	}

	public void validate(final Map<String, String> row, final UserAccountDto userAccountDtoResponse) {

		// User fields
		validateField(row, UserFieldNames.DNI_FIELD_NAME, userAccountDtoResponse.getDni());
		validateField(row, UserFieldNames.USERNAME_FIELD_NAME, userAccountDtoResponse.getUsername());
		validateField(row, UserFieldNames.PASSWORD_FIELD_NAME, userAccountDtoResponse.getPassword());
		validateField(row, UserFieldNames.EMAIL_FIELD_NAME, userAccountDtoResponse.getEmail());
		validateField(row, UserFieldNames.PHONE_FIELD_NAME, userAccountDtoResponse.getPhone());
		validateField(row, UserFieldNames.ADDRESS_FIELD_NAME, userAccountDtoResponse.getAddress());
		validateField(row, UserFieldNames.COUNTRY_FIELD_NAME, userAccountDtoResponse.getCountry());

		// Account fields
		validateField(row, AccountFieldNames.IBAN_FIELD_NAME, userAccountDtoResponse.getIban());
		validateField(row, AccountFieldNames.HOLDERNAME_FIELD_NAME, userAccountDtoResponse.getHolderName());
		validateBigDecimalField(row, AccountFieldNames.BALANCE_FIELD_NAME, userAccountDtoResponse.getBalance());
		validateField(row, AccountFieldNames.CURRENCY_FIELD_NAME, userAccountDtoResponse.getCurrency());
	}

	public void validate(final Map<String, String> row, final BankErrorInstance error) {

		validateField(row, BankErrorFieldNames.CODE_FIELD_NAME, error.getCode());
		validateField(row, BankErrorFieldNames.MESSAGE_FIELD_NAME, error.getMessage());
		validateField(row, BankErrorFieldNames.FIELD_FIELD_NAME, error.getField());
		validateField(row, BankErrorFieldNames.VALUE_FIELD_NAME, error.getValue());
	}
}
