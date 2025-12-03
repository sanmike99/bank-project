package com.project.bank.infrastructure.config;

import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.domain.serviceports.UserServicePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationBeanConfiguration {

	@Bean
	public CreateUserAccountUseCase userAccountUseCase(final UserServicePort userServicePort,
													   final AccountServicePort accountServicePort) {

		return new CreateUserAccountUseCase(userServicePort, accountServicePort);
	}
}
