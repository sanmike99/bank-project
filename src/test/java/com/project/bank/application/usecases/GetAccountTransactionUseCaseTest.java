package com.project.bank.application.usecases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.project.bank.application.ApplicationMother;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseOutput;
import com.project.bank.domain.DomainConstants;
import com.project.bank.domain.DomainMother;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.exceptions.BankException;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.exceptions.ValidationExceptions;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.domain.serviceports.TransactionServicePort;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GetAccountTransactionUseCaseTest {

	@Mock
	private AccountServicePort accountServicePort;

	@Mock
	private TransactionServicePort transactionServicePort;

	@InjectMocks
	private GetAccountTransactionUseCase getAccountTransactionUseCase;

	@Test
	void whenGetAccountTransactionGivenValidIbanShouldReturnAccountAndTransactionList() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();
		TransactionBo expectedTransactionBo = DomainMother.construct().transactionBoBuilder().build();
		List<TransactionBo> expectedTransactionBoList = List.of(expectedTransactionBo);

		final GetAccountTransactionUseCaseInput input =
			ApplicationMother.construct().getAccountTransactionUseCaseInputBuilder().build();

		// When
		when(accountServicePort.getAccount(expectedAccountBo.getIban())).thenReturn(expectedAccountBo);
		when(transactionServicePort.getTransactionList(expectedAccountBo.getIban()))
			.thenReturn(expectedTransactionBoList);

		GetAccountTransactionUseCaseOutput sut = getAccountTransactionUseCase.execute(input).join();

		// Then
		assertNotNull(sut);
		assertEquals(expectedAccountBo.getIban(), sut.iban());
		assertEquals(expectedAccountBo.getUsername(), sut.username());
		assertEquals(expectedAccountBo.getBalance(), sut.balance());
		assertNotNull(sut.transactions());
		assertEquals(expectedTransactionBo.getTransactionCode(), sut.transactions().getFirst().getTransactionCode());
		assertEquals(expectedTransactionBo.getIbanSource(), sut.transactions().getFirst().getIbanSource());
		assertEquals(expectedTransactionBo.getAmount(), sut.transactions().getFirst().getAmount());
		assertEquals(expectedTransactionBo.getCurrency(), sut.transactions().getFirst().getCurrency());
		assertEquals(expectedTransactionBo.getTransactionDate(), sut.transactions().getFirst().getTransactionDate());
		assertEquals(expectedTransactionBo.getTransactionType(), sut.transactions().getFirst().getTransactionType());
		assertEquals(expectedTransactionBo.getIbanDestination(), sut.transactions().getFirst().getIbanDestination());

		verify(accountServicePort, times(1)).getAccount(expectedAccountBo.getIban());
		verify(transactionServicePort, times(1)).getTransactionList(expectedAccountBo.getIban());
	}

	@Test
	void whenGetAccountTransactionGivenValidIbanInputAndIbanNotExistsInAccountRepositoryShouldReturnException() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder()
			.withIban("ES1214650100941234567890")
			.build();
		final GetAccountTransactionUseCaseInput input =
			ApplicationMother.construct().getAccountTransactionUseCaseInputBuilder()
				.withIban("ES1214650100941234567890")
				.build();

		// When
		when(accountServicePort.getAccount(expectedAccountBo.getIban())).thenThrow(
			InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.doThrow(expectedAccountBo.getIban()));

		BankException sut = assertThrows(BankException.class,
			() -> getAccountTransactionUseCase.execute(input));

		// Then
		assertNotNull(sut);
		assertEquals(InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.getCode(), sut.getCode());
		assertEquals("Account with IBAN %s not found.".formatted(expectedAccountBo.getIban()), sut.getMessage());

		verify(accountServicePort, times(1)).getAccount(expectedAccountBo.getIban());
		verify(transactionServicePort, never()).getTransactionList(expectedAccountBo.getIban());
	}

	@Test
	void whenGetAccountTransactionGivenInvalidAccountBoIbanInputShouldReturnException() {
		// Given
		final GetAccountTransactionUseCaseInput input =
			ApplicationMother.construct().getAccountTransactionUseCaseInputBuilder()
				.withIban("INVALID-IBAN")
				.build();

		// When
		BankException sut = assertThrows(BankException.class, () -> getAccountTransactionUseCase.execute(input));
		final List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		assertEquals(DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.getCode(), sut.getCode());
		assertEquals("The %s field must have the correct pattern.".formatted(DomainConstants.IBAN_FIELD_NAME),
			exceptions.getFirst().getMessage());

		verify(accountServicePort, never()).getAccount(input.iban());
		verify(transactionServicePort, never()).getTransactionList(input.iban());
	}
}
