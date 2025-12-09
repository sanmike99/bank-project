package com.project.bank.infrastructure.adapters.outbound.account;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.project.bank.domain.DomainMother;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.exceptions.BankException;
import com.project.bank.infrastructure.adapters.InfrastructureMother;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.AccountEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.AccountRepository;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MongoAccountServiceAdapterTest {

	@Mock
	private AccountRepository accountRepository;

	@InjectMocks
	private MongoAccountServiceAdapter mongoAccountServiceAdapter;

	@Test
	void whenCreateAccountWithValidAccountBoInputAndAccountNotExistsInRepositoryShouldReturnCreatedAccount() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();
		AccountEntity accountEntity = InfrastructureMother.construct().accountEntityBuilder().build();

		// When
		when(accountRepository.findById(expectedAccountBo.getIban())).thenReturn(Optional.empty());
		when(accountRepository.save(any(AccountEntity.class))).thenReturn(accountEntity);

		AccountBo sut = mongoAccountServiceAdapter.createAccount(expectedAccountBo);

		// Then
		assertNotNull(sut);
		assertEquals(expectedAccountBo.getIban(), sut.getIban());
		assertEquals(expectedAccountBo.getDni(), sut.getDni());
		assertEquals(expectedAccountBo.getUsername(), sut.getUsername());
		assertEquals(expectedAccountBo.getHolderName(), sut.getHolderName());
		assertEquals(expectedAccountBo.getBalance(), sut.getBalance());
		assertEquals(expectedAccountBo.getCurrency(), sut.getCurrency());

		verify(accountRepository, times(1)).findById(expectedAccountBo.getIban());
		verify(accountRepository, times(1)).save(any(AccountEntity.class));
	}

	@Test
	void whenCreateAccountWithValidAccountBoInputAndAccountAlreadyExistsInRepositoryShouldReturnException() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();
		AccountEntity accountEntity = InfrastructureMother.construct().accountEntityBuilder().build();

		// When
		when(accountRepository.findById(expectedAccountBo.getIban())).thenReturn(Optional.of(accountEntity));

		BankException sut =
			assertThrows(BankException.class, () -> mongoAccountServiceAdapter.createAccount(expectedAccountBo));

		assertNotNull(sut);
		assertEquals(InfrastructureExceptionsCatalog.ACCOUNT_ALREADY_EXISTS.getCode(), sut.getCode());
		assertEquals("Account with IBAN %s already exists on database."
			.formatted(expectedAccountBo.getIban()), sut.getMessage());

		verify(accountRepository, times(1)).findById(expectedAccountBo.getIban());
		verify(accountRepository, never()).save(any(AccountEntity.class));
	}

	@Test
	void whenGetAccountWithValidAccountBoIbanInputAndAccountExistsInRepositoryShouldReturnAccountBo() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();
		AccountEntity accountEntity = InfrastructureMother.construct().accountEntityBuilder().build();

		// When
		when(accountRepository.findById(expectedAccountBo.getIban())).thenReturn(Optional.of(accountEntity));

		AccountBo sut = mongoAccountServiceAdapter.getAccount(expectedAccountBo.getIban());

		// Then
		assertNotNull(sut);
		assertEquals(expectedAccountBo.getIban(), sut.getIban());
		assertEquals(expectedAccountBo.getDni(), sut.getDni());
		assertEquals(expectedAccountBo.getUsername(), sut.getUsername());
		assertEquals(expectedAccountBo.getHolderName(), sut.getHolderName());
		assertEquals(expectedAccountBo.getBalance(), sut.getBalance());
		assertEquals(expectedAccountBo.getCurrency(), sut.getCurrency());

		verify(accountRepository, times(1)).findById(expectedAccountBo.getIban());
	}

	@Test
	void whenGetAccountWithValidAccountBoIbanInputAndAccountNotExistsInRepositoryShouldReturnException() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();

		// When
		when(accountRepository.findById(expectedAccountBo.getIban())).thenReturn(Optional.empty());

		BankException sut =
			assertThrows(BankException.class, () -> mongoAccountServiceAdapter.getAccount(expectedAccountBo.getIban()));

		assertNotNull(sut);
		assertEquals(InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.getCode(), sut.getCode());
		assertEquals("Account with IBAN %s not found."
			.formatted(expectedAccountBo.getIban()), sut.getMessage());

		verify(accountRepository, times(1)).findById(expectedAccountBo.getIban());
	}

	@Test
	void whenUpdateAccountWithValidAccountBoInputAndAccountExistsInRepositoryShouldReturnUpdatedAccount() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder()
			.withBalance(BigDecimal.valueOf(500))
			.withHolderName("UPDATED_HOLDER_NAME")
			.build();
		AccountEntity accountEntity = InfrastructureMother.construct().accountEntityBuilder().build();
		AccountEntity updatedAccountEntity = InfrastructureMother.construct().accountEntityBuilder()
			.withBalance(BigDecimal.valueOf(500))
			.withHolderName("UPDATED_HOLDER_NAME")
			.build();

		// When
		when(accountRepository.findById(expectedAccountBo.getIban())).thenReturn(Optional.of(accountEntity));
		when(accountRepository.save(any(AccountEntity.class))).thenReturn(updatedAccountEntity);

		AccountBo sut = mongoAccountServiceAdapter.updateAccount(expectedAccountBo);

		// Then
		assertNotNull(sut);
		assertEquals(expectedAccountBo.getIban(), sut.getIban());
		assertEquals(expectedAccountBo.getDni(), sut.getDni());
		assertEquals(expectedAccountBo.getUsername(), sut.getUsername());
		assertEquals(expectedAccountBo.getHolderName(), sut.getHolderName());
		assertEquals(expectedAccountBo.getBalance(), sut.getBalance());
		assertEquals(expectedAccountBo.getCurrency(), sut.getCurrency());

		verify(accountRepository, times(1)).findById(expectedAccountBo.getIban());
		verify(accountRepository, times(1)).save(any(AccountEntity.class));
	}

	@Test
	void whenUpdateAccountWithValidAccountBoInputAndAccountNotExistsInRepositoryShouldReturnException() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();

		// When
		when(accountRepository.findById(expectedAccountBo.getIban())).thenReturn(Optional.empty());

		BankException sut =
			assertThrows(BankException.class, () -> mongoAccountServiceAdapter.updateAccount(expectedAccountBo));

		assertNotNull(sut);
		assertEquals(InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.getCode(), sut.getCode());
		assertEquals("Account with IBAN %s not found."
			.formatted(expectedAccountBo.getIban()), sut.getMessage());

		verify(accountRepository, times(1)).findById(expectedAccountBo.getIban());
		verify(accountRepository, never()).save(any(AccountEntity.class));
	}
}
