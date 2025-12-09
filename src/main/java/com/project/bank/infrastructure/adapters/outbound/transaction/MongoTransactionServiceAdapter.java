package com.project.bank.infrastructure.adapters.outbound.transaction;

import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.serviceports.TransactionServicePort;
import com.project.bank.infrastructure.adapters.outbound.persistence.PersistenceConverters;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.TransactionEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.TransactionRepository;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MongoTransactionServiceAdapter implements TransactionServicePort {

	private final TransactionRepository transactionRepository;

	@Override
	public List<TransactionBo> getTransactionList(final String ibanSource) {

		List<TransactionEntity> transactionEntities = transactionRepository.findByIbanSource(ibanSource);

		return transactionEntities.stream()
			.map(entity -> PersistenceConverters.to().transactionBoFrom(entity))
			.toList();
	}

	@Override
	public TransactionBo createTransaction(final TransactionBo newTransactionBo) {

		this.transactionRepository.findByTransactionCode(newTransactionBo.getTransactionCode())
			.ifPresent(transaction -> {
				throw InfrastructureExceptionsCatalog.TRANSACTION_ALREADY_EXISTS.doThrow(
					transaction.getTransactionCode()
				);
			});
		return PersistenceConverters.to().transactionBoFrom(
			this.transactionRepository.save(
				PersistenceConverters.to().transactionEntityFrom(newTransactionBo)
			)
		);
	}
}
