package com.project.bank.infrastructure.adapters.outbound.user.account;

import com.project.bank.domain.serviceports.UserAccountPort;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.UserAccountRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RestUserAccountAdapter implements UserAccountPort {

	private final UserAccountRepository userAccountRepository;
}
