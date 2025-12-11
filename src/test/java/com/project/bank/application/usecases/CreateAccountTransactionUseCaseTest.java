package com.project.bank.application.usecases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.project.bank.application.ApplicationMother;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput;
import com.project.bank.domain.DomainConstants;
import com.project.bank.domain.DomainMother;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.exceptions.BankException;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.exceptions.ValidationExceptions;
import com.project.bank.domain.model.TransactionType;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.domain.serviceports.TransactionServicePort;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreateAccountTransactionUseCaseTest {

	@Mock
	private AccountServicePort accountServicePort;

	@Mock
	private TransactionServicePort transactionServicePort;

	@InjectMocks
	private CreateAccountTransactionUseCase createAccountTransactionUseCase;

	@ParameterizedTest
	@EnumSource(value = TransactionType.class, names = {"DEPOSIT", "WITHDRAW"})
	void whenCreateAccountAndTransactionGivenValidBoInputShouldCreateTransactionAndUpdateSourceAccount(
		TransactionType transactionType) {
		// Given
		AccountBo currentAccountBo = DomainMother.construct().accountBoBuilder().build();
		TransactionBo expectedTransactionBo = DomainMother.construct().transactionBoBuilder()
			.withTransactionType(transactionType)
			.build();
		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withTransactionType(transactionType)
				.build();

		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder()
			.withBalance(transactionType.equals(TransactionType.DEPOSIT) ?
				currentAccountBo.getBalance().add(expectedTransactionBo.getAmount()) :
				currentAccountBo.getBalance().subtract(expectedTransactionBo.getAmount()))
			.build();

		// When
		when(accountServicePort.getAccount(currentAccountBo.getIban())).thenReturn(currentAccountBo);
		when(transactionServicePort.createTransaction(any(TransactionBo.class))).thenReturn(expectedTransactionBo);
		when(accountServicePort.updateAccount(any(AccountBo.class))).thenReturn(expectedAccountBo);

		CreateAccountTransactionUseCaseOutput sut = createAccountTransactionUseCase.execute(input).join();

		// Then
		assertNotNull(sut);
		assertEquals(expectedTransactionBo.getTransactionCode(), sut.transactionCode());
		assertEquals(expectedAccountBo.getIban(), sut.ibanSource());
		assertEquals(expectedAccountBo.getBalance(), sut.amount());
		assertEquals(expectedTransactionBo.getCurrency(), sut.currency());
		assertEquals(expectedTransactionBo.getTransactionDate(), sut.transactionDate());
		assertEquals(expectedTransactionBo.getDescription(), sut.description());
		assertEquals(expectedTransactionBo.getTransactionType(), sut.transactionType());
		assertEquals(expectedTransactionBo.getIbanDestination(), sut.ibanDestination());

		verify(accountServicePort, times(1)).getAccount(expectedAccountBo.getIban());
		verify(transactionServicePort, times(1)).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, times(1)).updateAccount(any(AccountBo.class));
	}

	@ParameterizedTest
	@EnumSource(value = TransactionType.class, names = {"TRANSFER", "PAYMENT"})
	void whenCreateAccountAndTransactionGivenValidBoInputShouldCreateTransactionAndUpdateSourceAndDestinationAccount(
		TransactionType transactionType) {
		// Given
		AccountBo currentAccountBo = DomainMother.construct().accountBoBuilder().build();
		TransactionBo expectedTransactionBo = DomainMother.construct().transactionBoBuilder()
			.withTransactionType(transactionType)
			.build();
		AccountBo destinationAccountBo = DomainMother.construct().accountBoBuilder()
			.withIban(expectedTransactionBo.getIbanDestination())
			.withBalance(currentAccountBo.getBalance().add(expectedTransactionBo.getAmount()))
			.build();

		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withTransactionType(transactionType)
				.build();

		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder()
			.withBalance(currentAccountBo.getBalance().subtract(expectedTransactionBo.getAmount()))
			.build();

		// When
		when(accountServicePort.getAccount(currentAccountBo.getIban())).thenReturn(currentAccountBo);
		when(accountServicePort.getAccount(destinationAccountBo.getIban())).thenReturn(destinationAccountBo);
		when(transactionServicePort.createTransaction(any(TransactionBo.class))).thenReturn(expectedTransactionBo);
		when(accountServicePort.updateAccount(any(AccountBo.class))).thenReturn(expectedAccountBo);

		CreateAccountTransactionUseCaseOutput sut = createAccountTransactionUseCase.execute(input).join();

		// Then
		assertNotNull(sut);
		assertEquals(expectedTransactionBo.getTransactionCode(), sut.transactionCode());
		assertEquals(expectedAccountBo.getIban(), sut.ibanSource());
		assertEquals(expectedAccountBo.getBalance(), sut.amount());
		assertEquals(expectedTransactionBo.getCurrency(), sut.currency());
		assertEquals(expectedTransactionBo.getTransactionDate(), sut.transactionDate());
		assertEquals(expectedTransactionBo.getDescription(), sut.description());
		assertEquals(expectedTransactionBo.getTransactionType(), sut.transactionType());
		assertEquals(expectedTransactionBo.getIbanDestination(), sut.ibanDestination());

		verify(accountServicePort, times(1)).getAccount(expectedAccountBo.getIban());
		verify(accountServicePort, times(1)).getAccount(destinationAccountBo.getIban());
		verify(transactionServicePort, times(1)).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, times(2)).updateAccount(any(AccountBo.class));
	}

	@ParameterizedTest
	@EnumSource(value = TransactionType.class, names = {"WITHDRAW", "TRANSFER", "PAYMENT"})
	void whenCreateAccountAndTransactionGivenValidBoInputAndOperationAmountGreaterThanBalanceShouldReturnException(
		TransactionType transactionType) {
		// Given
		AccountBo currentAccountBo = DomainMother.construct().accountBoBuilder()
			.withBalance(BigDecimal.valueOf(100))
			.build();

		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withTransactionType(transactionType)
				.withAmount(BigDecimal.valueOf(1000))
				.build();

		// When
		when(accountServicePort.getAccount(currentAccountBo.getIban())).thenReturn(currentAccountBo);

		BankException sut = assertThrows(BankException.class,
			() -> createAccountTransactionUseCase.execute(input));

		// Then
		assertNotNull(sut);
		assertEquals(DomainExceptionsCatalog.TRANSACTION_FUNDS_EXCEPTION.getCode(), sut.getCode());
		assertEquals("Cannot complete transaction. Insufficient funds.", sut.getMessage());

		verify(accountServicePort, times(1)).getAccount(currentAccountBo.getIban());
		verify(transactionServicePort, never()).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, never()).updateAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateAccountAndTransactionGivenValidBoInputAndTransactionCodeAlreadyExistsInAccountRepositoryShouldReturnException() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();

		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withTransactionType(TransactionType.DEPOSIT)
				.build();

		// When
		when(accountServicePort.getAccount(expectedAccountBo.getIban())).thenReturn(expectedAccountBo);
		when(transactionServicePort.createTransaction(any(TransactionBo.class))).thenThrow(
			InfrastructureExceptionsCatalog.TRANSACTION_ALREADY_EXISTS.doThrow());

		BankException sut = assertThrows(BankException.class,
			() -> createAccountTransactionUseCase.execute(input));

		// Then
		assertNotNull(sut);
		assertEquals(InfrastructureExceptionsCatalog.TRANSACTION_ALREADY_EXISTS.getCode(), sut.getCode());
		assertEquals("Transaction code already exists.", sut.getMessage());

		verify(accountServicePort, times(1)).getAccount(expectedAccountBo.getIban());
		verify(transactionServicePort, times(1)).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, never()).updateAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateAccountAndTransactionGivenValidBoInputAndIbanSourceNotExistsInAccountRepositoryShouldReturnException() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder()
			.withIban("ES1214650100941234567890")
			.build();
		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withIbanSource("ES1214650100941234567890")
				.build();

		// When
		when(accountServicePort.getAccount(expectedAccountBo.getIban())).thenThrow(
			InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.doThrow(expectedAccountBo.getIban()));

		BankException sut = assertThrows(BankException.class,
			() -> createAccountTransactionUseCase.execute(input));

		// Then
		assertNotNull(sut);
		assertEquals(InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.getCode(), sut.getCode());
		assertEquals("Account with IBAN %s not found.".formatted(expectedAccountBo.getIban()), sut.getMessage());

		verify(accountServicePort, times(1)).getAccount(expectedAccountBo.getIban());
		verify(transactionServicePort, never()).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, never()).updateAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateAccountAndTransactionGivenInvalidTransactionBoIbanSourceInputShouldReturnException() {
		// Given
		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withIbanSource("INVALID-IBAN-SOURCE")
				.build();

		// When
		BankException sut = assertThrows(BankException.class,
			() -> createAccountTransactionUseCase.execute(input));
		final List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		assertEquals(DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.getCode(), sut.getCode());
		assertEquals("The %s field must have the correct pattern.".formatted(DomainConstants.IBAN_SOURCE_FIELD_NAME),
			exceptions.getFirst().getMessage());

		verify(accountServicePort, never()).getAccount(input.ibanSource());
		verify(transactionServicePort, never()).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, never()).updateAccount(any(AccountBo.class));
	}

	@ParameterizedTest
	@EnumSource(value = TransactionType.class, names = {"TRANSFER", "PAYMENT"})
	void whenCreateAccountAndTransactionWithoutTransactionBoIbanDestinationInputShouldReturnException(
		TransactionType transactionType) {
		// Given
		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withTransactionType(transactionType)
				.withIbanDestination(null)
				.build();

		// When
		BankException sut = assertThrows(BankException.class,
			() -> createAccountTransactionUseCase.execute(input));
		final List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		assertEquals(DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.getCode(), sut.getCode());
		assertEquals("IBAN DESTINATION is required when TRANSFER or PAYMENT operation.",
			exceptions.getFirst().getMessage());

		verify(accountServicePort, never()).getAccount(input.ibanSource());
		verify(transactionServicePort, never()).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, never()).updateAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateAccountAndTransactionGivenInvalidTransactionBoIbanDestinationInputShouldReturnException() {
		// Given
		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withIbanDestination("INVALID-IBAN-DESTINATION")
				.build();

		// When
		BankException sut = assertThrows(BankException.class,
			() -> createAccountTransactionUseCase.execute(input));
		final List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		assertEquals(DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.getCode(), sut.getCode());
		assertEquals(
			"The %s field must have the correct pattern.".formatted(DomainConstants.IBAN_DESTINATION_FIELD_NAME),
			exceptions.getFirst().getMessage());

		verify(accountServicePort, never()).getAccount(input.ibanSource());
		verify(transactionServicePort, never()).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, never()).updateAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateAccountAndTransactionGivenInvalidTransactionBoAmountInputShouldReturnException() {
		// Given
		final CreateAccountTransactionUseCaseInput input =
			ApplicationMother.construct().createAccountTransactionUseCaseInputBuilder()
				.withAmount(BigDecimal.valueOf(-100))
				.build();

		// When
		BankException sut = assertThrows(BankException.class,
			() -> createAccountTransactionUseCase.execute(input));
		final List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		assertEquals(DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.getCode(), sut.getCode());
		assertEquals("The operation amount must be greater than 0.",
			exceptions.getFirst().getMessage());

		verify(accountServicePort, never()).getAccount(input.ibanSource());
		verify(transactionServicePort, never()).createTransaction(any(TransactionBo.class));
		verify(accountServicePort, never()).updateAccount(any(AccountBo.class));
	}
}
