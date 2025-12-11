package com.project.bank.infrastructure.adapters.inbound.validators;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.project.bank.domain.exceptions.BankException;
import com.project.bank.domain.exceptions.ValidationExceptions;
import com.project.bank.infrastructure.adapters.InfrastructureMother;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.util.List;
import org.junit.jupiter.api.Test;

class MandatoryValidationRulesTest {

	@Test
	void getUserAccountDtoMandatoryRulesGivenValidUserAccountDtoInputShouldNotReturnException() {
		// Given
		UserAccountDto userAccountDto = InfrastructureMother.construct().userAccountDtoBuilder().build();

		final Validator<UserAccountDto> validator = Validator.of(userAccountDto)
			.withRules(MandatoryValidationRules.getUserAccountDtoMandatoryRules());

		// When and Then
		assertDoesNotThrow(() -> validator.validate().throwExceptions());
	}

	@Test
	void getUserAccountDtoMandatoryRulesGivenNullDniInputShouldReturnException() {
		// Given
		UserAccountDto userAccountDto = InfrastructureMother.construct().userAccountDtoBuilder()
			.withDni(null)
			.build();

		final Validator<UserAccountDto> validator = Validator.of(userAccountDto)
			.withRules(MandatoryValidationRules.getUserAccountDtoMandatoryRules());

		// When
		BankException sut = assertThrows(BankException.class, () -> validator.validate().throwExceptions());
		List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		this.assertExceptionMandatoryFieldCode(exceptions);
	}

	@Test
	void getUserAccountDtoMandatoryRulesGivenNullIbanAndBalanceInputShouldReturnException() {
		// Given
		UserAccountDto userAccountDto = InfrastructureMother.construct().userAccountDtoBuilder()
			.withIban(null)
			.withBalance(null)
			.build();

		final Validator<UserAccountDto> validator = Validator.of(userAccountDto)
			.withRules(MandatoryValidationRules.getUserAccountDtoMandatoryRules());

		// When
		BankException sut = assertThrows(BankException.class, () -> validator.validate().throwExceptions());
		List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(2, exceptions.size());
		this.assertExceptionMandatoryFieldCode(exceptions);
	}

	@Test
	void getAccountTransactionDtoMandatoryRulesGivenValidAccountTransactionDtoInputShouldNotReturnException() {
		// Given
		AccountTransactionDto accountTransactionDto = InfrastructureMother.construct()
			.accountTransactionDtoBuilder()
			.build();

		final Validator<AccountTransactionDto> validator = Validator.of(accountTransactionDto)
			.withRules(MandatoryValidationRules.getAccountTransactionDtoMandatoryRules());

		// When and Then
		assertDoesNotThrow(() -> validator.validate().throwExceptions());
	}

	@Test
	void getAccountTransactionDtoMandatoryRulesGivenNullAccountTransactionDtoInputShouldReturnException() {
		// Given
		AccountTransactionDto accountTransactionDto = AccountTransactionDto.builder().build();

		final Validator<AccountTransactionDto> validator = Validator.of(accountTransactionDto)
			.withRules(MandatoryValidationRules.getAccountTransactionDtoMandatoryRules());

		// When
		BankException sut = assertThrows(BankException.class, () -> validator.validate().throwExceptions());
		List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(5, exceptions.size());
		this.assertExceptionMandatoryFieldCode(exceptions);
	}

	private void assertExceptionMandatoryFieldCode(List<BankException> exceptionList) {

		exceptionList.forEach(
			ex -> assertEquals(InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.getCode(), ex.getCode())
		);
	}
}
