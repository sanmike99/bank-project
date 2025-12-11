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
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.domain.DomainConstants;
import com.project.bank.domain.DomainMother;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.UserBo;
import com.project.bank.domain.exceptions.BankException;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.exceptions.ValidationExceptions;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.domain.serviceports.UserServicePort;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreateUserAccountUseCaseTest {

	@Mock
	private UserServicePort userServicePort;

	@Mock
	private AccountServicePort accountServicePort;

	@InjectMocks
	private CreateUserAccountUseCase createUserAccountUseCase;

	@Test
	void whenCreateUserAndAccountGivenValidBoInputAndBothNotExistsInRepositoriesShouldReturnCreatedUserAndAccount() {
		// Given
		UserBo expectedUserBo = DomainMother.construct().userBoBuilder().build();
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();
		final CreateUserAccountUseCaseInput input =
			ApplicationMother.construct().createUserAccountUseCaseInputBuilder().build();

		// When
		when(userServicePort.createUser(any(UserBo.class))).thenReturn(expectedUserBo);
		when(accountServicePort.createAccount(any(AccountBo.class))).thenReturn(expectedAccountBo);

		CreateUserAccountUseCaseOutput sut = createUserAccountUseCase.execute(input).join();

		// Then
		assertNotNull(sut);
		assertNotNull(sut);
		assertEquals(expectedUserBo.getDni(), sut.dni());
		assertEquals(expectedUserBo.getUsername(), sut.username());
		assertEquals(expectedUserBo.getPassword(), sut.password());
		assertEquals(expectedUserBo.getEmail(), sut.email());
		assertEquals(expectedUserBo.getPhone(), sut.phone());
		assertEquals(expectedUserBo.getAddress(), sut.address());
		assertEquals(expectedUserBo.getCountry(), sut.country());
		assertEquals(expectedAccountBo.getIban(), sut.iban());
		assertEquals(expectedAccountBo.getHolderName(), sut.holderName());
		assertEquals(expectedAccountBo.getBalance(), sut.balance());
		assertEquals(expectedAccountBo.getCurrency(), sut.currency());

		verify(userServicePort, times(1)).createUser(any(UserBo.class));
		verify(accountServicePort, times(1)).createAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateUserAndAccountGivenValidBoInputAndAccountAlreadyExistsInRepositoryShouldReturnException() {
		// Given
		UserBo expectedUserBo = DomainMother.construct().userBoBuilder().build();
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();
		final CreateUserAccountUseCaseInput input =
			ApplicationMother.construct().createUserAccountUseCaseInputBuilder().build();

		// When
		when(userServicePort.createUser(any(UserBo.class))).thenReturn(expectedUserBo);
		when(accountServicePort.createAccount(any(AccountBo.class))).thenThrow(
			InfrastructureExceptionsCatalog.ACCOUNT_ALREADY_EXISTS.doThrow(expectedAccountBo.getIban()));

		BankException sut = assertThrows(BankException.class, () -> createUserAccountUseCase.execute(input));

		// Then
		assertNotNull(sut);
		assertEquals(InfrastructureExceptionsCatalog.ACCOUNT_ALREADY_EXISTS.getCode(), sut.getCode());
		assertEquals("Account with IBAN %s already exists on database.".formatted(expectedAccountBo.getIban()),
			sut.getMessage());

		verify(userServicePort, times(1)).createUser(any(UserBo.class));
		verify(accountServicePort, times(1)).createAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateUserAndAccountGivenInvalidUserBoInputShouldReturnException() {
		// Given
		final CreateUserAccountUseCaseInput input =
			ApplicationMother.construct().createUserAccountUseCaseInputBuilder()
				.withDni("INVALID-DNI")
				.build();

		// When
		BankException sut = assertThrows(BankException.class, () -> createUserAccountUseCase.execute(input));
		final List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		assertEquals(DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.getCode(), sut.getCode());
		assertEquals("Dni incorrect format. Must have 8 digits and one letter.",
			exceptions.getFirst().getMessage());

		verify(userServicePort, never()).createUser(any(UserBo.class));
		verify(accountServicePort, never()).createAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateUserAndAccountGivenInvalidAccountBoIbanInputShouldReturnException() {
		// Given
		final CreateUserAccountUseCaseInput input =
			ApplicationMother.construct().createUserAccountUseCaseInputBuilder()
				.withIban("INVALID-IBAN")
				.build();

		// When
		BankException sut = assertThrows(BankException.class, () -> createUserAccountUseCase.execute(input));
		final List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		assertEquals(DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.getCode(), sut.getCode());
		assertEquals("The %s field must have the correct pattern.".formatted(DomainConstants.IBAN_FIELD_NAME),
			exceptions.getFirst().getMessage());

		verify(userServicePort, never()).createUser(any(UserBo.class));
		verify(accountServicePort, never()).createAccount(any(AccountBo.class));
	}

	@Test
	void whenCreateUserAndAccountGivenInvalidAccountBoBalanceInputShouldReturnException() {
		// Given
		final CreateUserAccountUseCaseInput input =
			ApplicationMother.construct().createUserAccountUseCaseInputBuilder()
				.withBalance(BigDecimal.valueOf(-100))
				.build();

		// When
		BankException sut = assertThrows(BankException.class, () -> createUserAccountUseCase.execute(input));
		final List<BankException> exceptions = sut.getValidationExceptions(ValidationExceptions.class).getExceptions();

		// Then
		assertNotNull(sut);
		assertEquals(1, exceptions.size());
		assertEquals(DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.getCode(), sut.getCode());
		assertEquals("Balance can't be negative.",
			exceptions.getFirst().getMessage());

		verify(userServicePort, never()).createUser(any(UserBo.class));
		verify(accountServicePort, never()).createAccount(any(AccountBo.class));
	}
}
