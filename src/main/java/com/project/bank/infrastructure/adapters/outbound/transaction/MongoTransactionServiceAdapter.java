package com.project.bank.infrastructure.adapters.outbound.transaction;

import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.serviceports.TransactionServicePort;
import com.project.bank.infrastructure.adapters.outbound.persistence.PersistenceConverters;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.TransactionRepository;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MongoTransactionServiceAdapter implements TransactionServicePort {

	private final TransactionRepository transactionRepository;

	@Override
	public TransactionBo createTransaction(final TransactionBo newTransactionBo) {

		this.transactionRepository.findByTransactionCode(newTransactionBo.getTransactionCode())
			.ifPresent(transaction -> {
				throw InfrastructureExceptionsCatalog.TRANSACTION_ALREADY_EXISTS.doThrow(
					transaction.getTransactionCode()
				);
			});
		return PersistenceConverters.to().transactionBoBuilderFrom(
			this.transactionRepository.save(
				PersistenceConverters.to().transactionEntityBuilderFrom(newTransactionBo).build()
			)
		).build();
	}
}
