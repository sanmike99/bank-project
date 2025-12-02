package com.project.bank.infrastructure.adapters.outbound.persistence;

import com.project.bank.domain.bo.UserAccountBo;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserAccountEntity;

public class PersistenceConverters {

	private static final PersistenceConverters SINGLETON_INSTANCE = new PersistenceConverters();

	private PersistenceConverters() {}

	public static PersistenceConverters to() {

		return SINGLETON_INSTANCE;
	}

	public UserAccountEntity UserAccountEntityFrom(UserAccountBo userAccountBo) {

		return UserAccountEntity.builder()
			.withId(userAccountBo.getId())
			.withUsername(userAccountBo.getUsername())
			.withPassword(userAccountBo.getPassword())
			.withHolderName(userAccountBo.getHolderName())
			.withIban(userAccountBo.getIban())
			.withBalance(userAccountBo.getBalance())
			.withEmail(userAccountBo.getEmail())
			.withPhone(userAccountBo.getPhone())
			.withAddress(userAccountBo.getAddress())
			.withCountry(userAccountBo.getCountry())
			.build();
	}

	public UserAccountBo UserAccountBoFrom(UserAccountEntity userAccountEntity) {

		return UserAccountBo.builder()
			.withId(userAccountEntity.getId())
			.withUsername(userAccountEntity.getUsername())
			.withPassword(userAccountEntity.getPassword())
			.withHolderName(userAccountEntity.getHolderName())
			.withIban(userAccountEntity.getIban())
			.withBalance(userAccountEntity.getBalance())
			.withEmail(userAccountEntity.getEmail())
			.withPhone(userAccountEntity.getPhone())
			.withAddress(userAccountEntity.getAddress())
			.withCountry(userAccountEntity.getCountry())
			.build();
	}
}
