package com.project.bank.infrastructure.config;

import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.domain.serviceports.UserAccountPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationBeanConfiguration {

	@Bean
	public CreateUserAccountUseCase userAccountUseCase(final UserAccountPort userAccountPort) {

		return new CreateUserAccountUseCase(userAccountPort);
	}
}
