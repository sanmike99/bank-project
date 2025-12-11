package com.project.bank.infrastructure;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.project.bank.domain.DomainMother.AccountBoTestValues;
import com.project.bank.domain.exceptions.BankException;
import com.project.bank.domain.exceptions.ValidationExceptions;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorInstance;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorResponse;
import com.project.bank.infrastructure.exceptions.GlobalExceptionsHandler;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


@ExtendWith(MockitoExtension.class)
class GlobalExceptionsHandlerTest {

	@Mock
	private BankException bankException;

	@Mock
	private ValidationExceptions validationExceptions;

	@InjectMocks
	private GlobalExceptionsHandler handler;

	@Test
	void handleBankExceptionWithValidationExceptionsShouldReturnBadRequestWithInnerErrors() {
		// Given
		BankException inner1 = mock(BankException.class);
		BankException inner2 = mock(BankException.class);

		// when
		when(bankException.getValidationExceptions()).thenReturn(validationExceptions);
		when(bankException.getValidationExceptions(ValidationExceptions.class))
			.thenReturn(validationExceptions);

		when(inner1.getCode()).thenReturn("VALIDATION_1");
		when(inner1.getMessage()).thenReturn("First validation error");

		when(inner2.getCode()).thenReturn("VALIDATION_2");
		when(inner2.getMessage()).thenReturn("Second validation error");

		when(validationExceptions.getExceptions())
			.thenReturn(List.of(inner1, inner2));

		ResponseEntity<BankErrorResponse> response = handler.handleBankException(bankException);

		// then
		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		assertThat(response.getBody()).isNotNull();
		assertThat(response.getBody().getErrors()).hasSize(2);

		BankErrorInstance error1 = response.getBody().getErrors().get(0);
		BankErrorInstance error2 = response.getBody().getErrors().get(1);

		assertThat(error1.getCode()).isEqualTo("VALIDATION_1");
		assertThat(error1.getMessage()).isEqualTo("First validation error");
		assertThat(error2.getCode()).isEqualTo("VALIDATION_2");
		assertThat(error2.getMessage()).isEqualTo("Second validation error");
	}

	@Test
	void handleBankExceptionWhenCodeIsInExceptionStatusMapShouldReturnConfiguredStatus() {
		// given
		String code = InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.getCode();

		// when
		when(bankException.getValidationExceptions()).thenReturn(null);
		when(bankException.getCode()).thenReturn(code);
		when(bankException.getMessage()).thenReturn(
			"Account with IBAN %s not found.".formatted(AccountBoTestValues.TEST_IBAN));

		ResponseEntity<BankErrorResponse> response = handler.handleBankException(bankException);

		// then
		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
		assertThat(response.getBody()).isNotNull();
		assertThat(response.getBody().getErrors()).hasSize(1);

		BankErrorInstance error = response.getBody().getErrors().getFirst();
		assertThat(error.getCode()).isEqualTo(code);
		assertThat(error.getMessage()).isEqualTo(
			"Account with IBAN %s not found.".formatted(AccountBoTestValues.TEST_IBAN));
	}

	@Test
	void handleBankExceptionWhenCodeIsNotInExceptionStatusMapShouldReturnInternalServerError() {
		// given
		when(bankException.getValidationExceptions()).thenReturn(null);
		when(bankException.getCode()).thenReturn("INTERNAL_SERVER_ERROR");
		when(bankException.getMessage()).thenReturn("INTERNAL SERVER ERROR");

		// when
		ResponseEntity<BankErrorResponse> response = handler.handleBankException(bankException);

		// then
		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
		assertThat(response.getBody()).isNotNull();
		assertThat(response.getBody().getErrors()).hasSize(1);

		BankErrorInstance error = response.getBody().getErrors().get(0);
		assertThat(error.getCode()).isEqualTo("INTERNAL_SERVER_ERROR");
		assertThat(error.getMessage()).isEqualTo("INTERNAL SERVER ERROR");
	}
}
