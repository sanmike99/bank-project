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
	public AccountBo getAccount(final String iban) {

		return PersistenceConverters.to().accountBoFrom(
			this.accountRepository.findById(iban).orElseThrow(
				() -> new RuntimeException("Account with IBAN " + iban + " not found"))
		);
	}

	@Override
	public AccountBo createAccount(final AccountBo accountBo) {

		this.accountRepository.findById(accountBo.getIban())
			.ifPresent(account -> {
				throw new RuntimeException("Account already exists");
			});
		return PersistenceConverters.to().accountBoFrom(
			this.accountRepository.save(
				PersistenceConverters.to().accountEntityFrom(accountBo)
			)
		);
	}

	@Override
	public AccountBo updateAccount(final AccountBo accountBo) {

		AccountBo currentAccountBo = this.getAccount(accountBo.getIban());
		AccountBo updatedAccountBo = updateBalanceInAccount(currentAccountBo, accountBo);

		return PersistenceConverters.to().accountBoFrom(
			this.accountRepository.save(
				PersistenceConverters.to().accountEntityFrom(updatedAccountBo)
			)
		);
	}

	private AccountBo updateBalanceInAccount(AccountBo currentAccountBo, AccountBo accountBo) {

		return AccountBo.builder()
			.withIban(currentAccountBo.getIban())
			.withDni(currentAccountBo.getDni())
			.withUsername(currentAccountBo.getUsername())
			.withHolderName(currentAccountBo.getHolderName())
			.withBalance(currentAccountBo.getBalance().subtract(accountBo.getBalance()))
			.withCurrency(currentAccountBo.getCurrency())
			.build();
	}
}
