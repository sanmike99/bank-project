package com.project.bank.infrastructure.adapters.outbound.user.account;

import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.serviceports.UserAccountPort;
import com.project.bank.infrastructure.adapters.outbound.persistence.PersistenceConverters;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.UserAccountRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RestUserAccountAdapter implements UserAccountPort {

	private final UserAccountRepository userAccountRepository;

	@Override
	public AccountBo createUserAccount(AccountBo newAccountBo) {

//		this.userAccountRepository.findById(newAccountBo.getId())
//			.ifPresent(user -> {
//				throw new RuntimeException("UserAccount already exists");
//			});

		return PersistenceConverters.to().UserAccountBoFrom(
			userAccountRepository.save(
				PersistenceConverters.to().UserAccountEntityFrom(newAccountBo)
			)
		);
	}
}
