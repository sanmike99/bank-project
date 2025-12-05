package com.project.bank.infrastructure.adapters.outbound.account;

import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.infrastructure.adapters.outbound.persistence.PersistenceConverters;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.AccountRepository;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MongoAccountServiceAdapter implements AccountServicePort {

	private final AccountRepository accountRepository;

	@Override
	public AccountBo getAccount(final String iban) {

		return PersistenceConverters.to().accountBoFrom(
			this.accountRepository.findById(iban).orElseThrow(
				() -> InfrastructureExceptionsCatalog.ACCOUNT_NOT_FOUND.doThrow(
					iban
				))
		);
	}

	@Override
	public AccountBo createAccount(final AccountBo accountBo) {

		this.accountRepository.findById(accountBo.getIban())
			.ifPresent(account -> {
				throw InfrastructureExceptionsCatalog.ACCOUNT_ALREADY_EXISTS.doThrow(
					accountBo.getIban()
				);
			});
		return PersistenceConverters.to().accountBoFrom(
			this.accountRepository.save(
				PersistenceConverters.to().accountEntityFrom(accountBo)
			)
		);
	}

	@Override
	public AccountBo updateAccount(final AccountBo accountBo) {

		this.getAccount(accountBo.getIban());

		return PersistenceConverters.to().accountBoFrom(
			this.accountRepository.save(
				PersistenceConverters.to().accountEntityFrom(accountBo)
			)
		);
	}
}
