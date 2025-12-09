package com.project.bank.infrastructure.adapters.outbound.persistence.repositories;

import com.project.bank.infrastructure.adapters.outbound.persistence.entities.TransactionEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TransactionRepository extends MongoRepository<TransactionEntity, String> {

	Optional<TransactionEntity> findByTransactionCode(String transactionCode);

	List<TransactionEntity> findByIbanSource(String ibanSource);
}
