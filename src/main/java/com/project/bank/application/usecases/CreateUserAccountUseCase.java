package com.project.bank.application.usecases;

import com.project.bank.application.usecaseports.UseCase;
import com.project.bank.application.usecaseports.UseCaseInput;
import com.project.bank.application.usecaseports.UseCaseOutput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.GetUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.GetUserAccountUseCaseOutput;
import com.project.bank.domain.serviceports.UserAccountPort;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CreateUserAccountUseCase implements UseCase<GetUserAccountUseCaseInput, GetUserAccountUseCaseOutput> {

	private final UserAccountPort userAccountPort;

	@Override
	public CompletableFuture<GetUserAccountUseCaseOutput> execute(final GetUserAccountUseCaseInput input) {

		return null;
	}

	public record GetUserAccountUseCaseInput() implements UseCaseInput {}

	public record GetUserAccountUseCaseOutput() implements UseCaseOutput {}
}
