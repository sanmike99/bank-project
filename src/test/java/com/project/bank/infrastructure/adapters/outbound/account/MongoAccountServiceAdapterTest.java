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
import com.project.bank.infrastructure.adapters.InfrastructureMother;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.AccountEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.AccountRepository;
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
	void whenValidAccountBoInputAndAccountNotExistsInRepositoryShouldReturnCreatedAccount() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();
		AccountEntity accountEntity = InfrastructureMother.construct().accountEntityBuilder().build();

		// When
		when(accountRepository.findById(expectedAccountBo.getIban())).thenReturn(Optional.empty());
		when(accountRepository.save(any(AccountEntity.class))).thenReturn(accountEntity);

		AccountBo sut = mongoAccountServiceAdapter.createAccount(expectedAccountBo);

		// Then
		assertNotNull(sut);
		assertEquals(expectedAccountBo.getDni(), sut.getDni());
		assertEquals(expectedAccountBo.getUsername(), sut.getUsername());
		assertEquals(expectedAccountBo.getHolderName(), sut.getHolderName());
		assertEquals(expectedAccountBo.getBalance(), sut.getBalance());
		assertEquals(expectedAccountBo.getCurrency(), sut.getCurrency());

		verify(accountRepository, times(1)).findById(expectedAccountBo.getIban());
		verify(accountRepository, times(1)).save(any(AccountEntity.class));
	}

	@Test
	void whenValidAccountBoInputAndAccountAlreadyExistsInRepositoryShouldReturnException() {
		// Given
		AccountBo expectedAccountBo = DomainMother.construct().accountBoBuilder().build();
		AccountEntity accountEntity = InfrastructureMother.construct().accountEntityBuilder().build();

		// When
		when(accountRepository.findById(expectedAccountBo.getIban())).thenReturn(Optional.of(accountEntity));

		RuntimeException sut =
			assertThrows(RuntimeException.class, () -> mongoAccountServiceAdapter.createAccount(expectedAccountBo));

		assertNotNull(sut);
		assertEquals("Account already exists", sut.getMessage());

		verify(accountRepository, times(1)).findById(expectedAccountBo.getIban());
		verify(accountRepository, never()).save(any(AccountEntity.class));
	}

}
