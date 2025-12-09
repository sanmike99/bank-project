package com.project.bank.infrastructure.config;

import com.project.bank.application.usecases.CreateAccountTransactionUseCase;
import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.application.usecases.GetAccountTransactionUseCase;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.domain.serviceports.TransactionServicePort;
import com.project.bank.domain.serviceports.UserServicePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationBeanConfiguration {

	@Bean
	public CreateUserAccountUseCase createUserAccountUseCase(final UserServicePort userServicePort,
															 final AccountServicePort accountServicePort) {

		return new CreateUserAccountUseCase(userServicePort, accountServicePort);
	}

	@Bean
	public CreateAccountTransactionUseCase createAccountTransactionUseCase(final AccountServicePort accountServicePort,
																		   final TransactionServicePort transactionServicePort) {

		return new CreateAccountTransactionUseCase(accountServicePort, transactionServicePort);
	}

	@Bean
	public GetAccountTransactionUseCase getAccountTransactionUseCase(final AccountServicePort accountServicePort,
																	 final TransactionServicePort transactionServicePort) {

		return new GetAccountTransactionUseCase(accountServicePort, transactionServicePort);
	}
}
