package com.project.bank.application.usecases;

import com.project.bank.application.usecases.UserAccountUseCase.GetUserAccountUseCaseInput;
import com.project.bank.application.usecases.UserAccountUseCase.GetUserAccountUseCaseOutput;
import com.project.bank.application.usecases.ports.UseCase;
import com.project.bank.application.usecases.ports.UseCaseInput;
import com.project.bank.application.usecases.ports.UseCaseOutput;
import com.project.bank.domain.serviceports.UserAccountPort;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class UserAccountUseCase implements UseCase<GetUserAccountUseCaseInput, GetUserAccountUseCaseOutput> {

	private final UserAccountPort userAccountPort;

	@Override
	public CompletableFuture<GetUserAccountUseCaseOutput> execute(final GetUserAccountUseCaseInput input) {

		return null;
	}

	public record GetUserAccountUseCaseInput() implements UseCaseInput {}

	public record GetUserAccountUseCaseOutput() implements UseCaseOutput {}
}
