package com.project.bank.infrastructure.adapters.outbound.persistence.repositories;

import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<UserEntity, String> {
}
