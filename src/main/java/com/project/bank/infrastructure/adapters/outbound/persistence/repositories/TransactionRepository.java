package com.project.bank.infrastructure.adapters.outbound.persistence.repositories;

import com.project.bank.infrastructure.adapters.outbound.persistence.entities.TransactionEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TransactionRepository extends MongoRepository<TransactionEntity, String> {
}
