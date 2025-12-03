package com.project.bank.infrastructure.adapters.outbound.persistence;

import com.project.bank.domain.bo.AccountBo;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserAccountEntity;

public class PersistenceConverters {

	private static final PersistenceConverters SINGLETON_INSTANCE = new PersistenceConverters();

	private PersistenceConverters() {}

	public static PersistenceConverters to() {

		return SINGLETON_INSTANCE;
	}

	public UserAccountEntity UserAccountEntityFrom(AccountBo accountBo) {

		return UserAccountEntity.builder()
			.withIban(accountBo.getIban())
			.withUsername(accountBo.getUsername())
			.withHolderName(accountBo.getHolderName())
			.withBalance(accountBo.getBalance())
			.build();
	}

	public AccountBo UserAccountBoFrom(UserAccountEntity userAccountEntity) {

		return AccountBo.builder()
			.withIban(userAccountEntity.getIban())
			.withUsername(userAccountEntity.getUsername())
			.withHolderName(userAccountEntity.getHolderName())
			.withBalance(userAccountEntity.getBalance())
			.build();
	}
}
