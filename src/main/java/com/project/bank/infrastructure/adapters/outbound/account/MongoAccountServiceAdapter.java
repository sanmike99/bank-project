package com.project.bank.infrastructure.adapters.outbound.account;

import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.infrastructure.adapters.outbound.persistence.PersistenceConverters;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.AccountRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MongoAccountServiceAdapter implements AccountServicePort {

	private final AccountRepository accountRepository;

	@Override
	public AccountBo createAccount(final AccountBo newAccountBo) {

		this.accountRepository.findById(newAccountBo.getIban())
			.ifPresent(account -> {
				throw new RuntimeException("Account already exists");
			});
		return PersistenceConverters.to().accountBoFrom(
			this.accountRepository.save(
				PersistenceConverters.to().accountEntityFrom(newAccountBo)
			)
		);
	}
}
