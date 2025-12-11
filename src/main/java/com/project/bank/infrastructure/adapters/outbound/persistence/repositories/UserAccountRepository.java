package com.project.bank.infrastructure.adapters.outbound.persistence.repositories;

import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserAccountEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserAccountRepository extends MongoRepository<UserAccountEntity, String> {
}
