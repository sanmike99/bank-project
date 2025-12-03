package com.project.bank.infrastructure.adapters.outbound.persistence.repositories;

import com.project.bank.infrastructure.adapters.outbound.persistence.entities.AccountEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AccountRepository extends MongoRepository<AccountEntity, String> {
}
