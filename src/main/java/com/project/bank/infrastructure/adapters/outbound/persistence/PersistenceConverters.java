package com.project.bank.infrastructure.adapters.outbound.persistence;

import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.UserBo;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.AccountEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserEntity;

public class PersistenceConverters {

	private static final PersistenceConverters SINGLETON_INSTANCE = new PersistenceConverters();

	private PersistenceConverters() {}

	public static PersistenceConverters to() {

		return SINGLETON_INSTANCE;
	}

	public AccountEntity accountEntityFrom(AccountBo accountBo) {

		return AccountEntity.builder()
			.withId(accountBo.getIban())
			.withIban(accountBo.getIban())
			.withDni(accountBo.getDni())
			.withUsername(accountBo.getUsername())
			.withHolderName(accountBo.getHolderName())
			.withBalance(accountBo.getBalance())
			.withCurrency(accountBo.getCurrency())
			.build();
	}

	public AccountBo accountBoFrom(AccountEntity accountEntity) {

		return AccountBo.builder()
			.withIban(accountEntity.getIban())
			.withDni(accountEntity.getDni())
			.withUsername(accountEntity.getUsername())
			.withHolderName(accountEntity.getHolderName())
			.withBalance(accountEntity.getBalance())
			.withCurrency(accountEntity.getCurrency())
			.build();
	}

	public UserEntity userEntityFrom(UserBo userBo) {

		return UserEntity.builder()
			.withId(userBo.getDni())
			.withDni(userBo.getDni())
			.withUsername(userBo.getUsername())
			.withPassword(userBo.getPassword())
			.withEmail(userBo.getEmail())
			.withPhone(userBo.getPhone())
			.withAddress(userBo.getAddress())
			.withCountry(userBo.getCountry())
			.build();
	}

	public UserBo userBoFrom(UserEntity userEntity) {

		return UserBo.builder()
			.withDni(userEntity.getDni())
			.withUsername(userEntity.getUsername())
			.withPassword(userEntity.getPassword())
			.withEmail(userEntity.getEmail())
			.withPhone(userEntity.getPhone())
			.withAddress(userEntity.getAddress())
			.withCountry(userEntity.getCountry())
			.build();
	}
}
