package com.project.bank.infrastructure.exceptions;

import com.project.bank.domain.exceptions.BankException;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.exceptions.ValidationExceptions;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorInstance;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorResponse;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionsHandler {

	private static final Map<String, HttpStatus> EXCEPTION_STATUS_MAP = Map.ofEntries(
		Map.entry(InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.getCode(), HttpStatus.NOT_FOUND),
		Map.entry(InfrastructureExceptionsCatalog.ACCOUNT_ALREADY_EXISTS.getCode(), HttpStatus.CONFLICT),
		Map.entry(InfrastructureExceptionsCatalog.TRANSACTION_ALREADY_EXISTS.getCode(), HttpStatus.CONFLICT),
		Map.entry(InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.getCode(), HttpStatus.BAD_REQUEST),
		Map.entry(DomainExceptionsCatalog.TRANSACTION_FUNDS_EXCEPTION.getCode(), HttpStatus.BAD_REQUEST)
	);

	@ExceptionHandler({BankException.class})
	public ResponseEntity<BankErrorResponse> handleBankException(final BankException exception) {

		if (exception.getValidationExceptions() instanceof ValidationExceptions) {
			return new ResponseEntity<>(
				BankErrorResponse.builder().withErrors(this.generateErrorsInnerList(exception)).build(),
				HttpStatus.BAD_REQUEST
			);
		}

		return new ResponseEntity<>(
			BankErrorResponse.builder().withErrors(List.of(buildBankErrorInstance(exception))).build(),
			EXCEPTION_STATUS_MAP.getOrDefault(exception.getCode(), HttpStatus.INTERNAL_SERVER_ERROR)
		);
	}

	private BankErrorInstance buildBankErrorInstance(BankException exception) {

		return BankErrorInstance.builder()
			.withCode(exception.getCode())
			.withMessage(exception.getMessage())
			.build();
	}

	private List<BankErrorInstance> generateErrorsInnerList(BankException exception) {

		return exception.getValidationExceptions(ValidationExceptions.class).getExceptions().stream()
			.map(this::buildBankErrorInstance)
			.toList();
	}
}
