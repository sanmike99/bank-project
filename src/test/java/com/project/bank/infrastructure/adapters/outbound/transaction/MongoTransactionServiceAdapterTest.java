package com.project.bank.infrastructure.adapters.outbound.transaction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.project.bank.domain.DomainMother;
import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.exceptions.BankException;
import com.project.bank.infrastructure.adapters.InfrastructureMother;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.TransactionEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.TransactionRepository;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MongoTransactionServiceAdapterTest {

	@Mock
	private TransactionRepository transactionRepository;

	@InjectMocks
	private MongoTransactionServiceAdapter mongoTransactionServiceAdapter;

	@Test
	void whenValidTransactionBoInputAndTransactionCodeNotExistsInRepositoryShouldReturnCreatedTransaction() {
		// Given
		TransactionBo expectedTransactionBo = DomainMother.construct().transactionBoBuilder().build();
		TransactionEntity transactionEntity = InfrastructureMother.construct().transactionEntityBuilder().build();

		// When
		when(transactionRepository.findByTransactionCode(expectedTransactionBo.getTransactionCode()))
			.thenReturn(Optional.empty());
		when(transactionRepository.save(any(TransactionEntity.class))).thenReturn(transactionEntity);

		TransactionBo sut = mongoTransactionServiceAdapter.createTransaction(expectedTransactionBo);

		// Then
		assertNotNull(sut);
		assertEquals(expectedTransactionBo.getTransactionCode(), sut.getTransactionCode());
		assertEquals(expectedTransactionBo.getIbanSource(), sut.getIbanSource());
		assertEquals(expectedTransactionBo.getAmount(), sut.getAmount());
		assertEquals(expectedTransactionBo.getCurrency(), sut.getCurrency());
		assertEquals(expectedTransactionBo.getTransactionDate(), sut.getTransactionDate());
		assertEquals(expectedTransactionBo.getDescription(), sut.getDescription());
		assertEquals(expectedTransactionBo.getTransactionType(), sut.getTransactionType());
		assertEquals(expectedTransactionBo.getIbanDestination(), sut.getIbanDestination());

		verify(transactionRepository, times(1)).findByTransactionCode(expectedTransactionBo.getTransactionCode());
		verify(transactionRepository, times(1)).save(any(TransactionEntity.class));
	}

	@Test
	void whenValidTransactionBoInputAndTransactionAlreadyExistsInRepositoryShouldReturnException() {
		// Given
		TransactionBo expectedTransactionBo = DomainMother.construct().transactionBoBuilder().build();
		TransactionEntity TransactionEntity = InfrastructureMother.construct().transactionEntityBuilder().build();

		// When
		when(transactionRepository.findByTransactionCode(expectedTransactionBo.getTransactionCode()))
			.thenReturn(Optional.of(TransactionEntity));

		BankException sut =
			assertThrows(BankException.class,
				() -> mongoTransactionServiceAdapter.createTransaction(expectedTransactionBo));

		assertNotNull(sut);
		assertEquals(InfrastructureExceptionsCatalog.TRANSACTION_ALREADY_EXISTS.getCode(), sut.getCode());
		assertEquals("Transaction code already exists.", sut.getMessage());

		verify(transactionRepository, times(1))
			.findByTransactionCode(expectedTransactionBo.getTransactionCode());
		verify(transactionRepository, never()).save(any(TransactionEntity.class));
	}
}
