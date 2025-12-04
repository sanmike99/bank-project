package com.project.bank.application.usecases;

import com.project.bank.application.usecaseports.UseCase;
import com.project.bank.application.usecaseports.UseCaseInput;
import com.project.bank.application.usecaseports.UseCaseOutput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput;
import com.project.bank.domain.serviceports.AccountServicePort;
import java.util.concurrent.CompletableFuture;

public class CreateAccountTransactionUseCase
	implements UseCase<CreateAccountTransactionUseCaseInput, CreateAccountTransactionUseCaseOutput> {

	private AccountServicePort accountServicePort;

	@Override
	public CompletableFuture<CreateAccountTransactionUseCaseOutput> execute(
		final CreateAccountTransactionUseCaseInput input) {

		return null;
	}

	public record CreateAccountTransactionUseCaseInput() implements UseCaseInput {

	}

	public record CreateAccountTransactionUseCaseOutput() implements UseCaseOutput {

	}
}
