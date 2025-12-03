package com.project.bank.application.usecases;

import com.project.bank.application.ApplicationConverters;
import com.project.bank.application.usecaseports.UseCase;
import com.project.bank.application.usecaseports.UseCaseInput;
import com.project.bank.application.usecaseports.UseCaseOutput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.serviceports.UserAccountPort;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.Builder;

@AllArgsConstructor
public class CreateUserAccountUseCase implements
	UseCase<CreateUserAccountUseCaseInput, CreateUserAccountUseCaseOutput> {

	private final UserAccountPort userAccountPort;

	@Override
	public CompletableFuture<CreateUserAccountUseCaseOutput> execute(final CreateUserAccountUseCaseInput input) {

		AccountBo accountBo = ApplicationConverters.to().UserAccountBoFrom(input);
		accountBo.validate().throwExceptions();

		final AccountBo createdAccountBo = userAccountPort.createUserAccount(accountBo);
		return CompletableFuture.completedFuture(
			ApplicationConverters.to().CreateUserAccountUseCaseOutputFrom(createdAccountBo)
		);
	}

	@Builder(setterPrefix = "with")
	public record CreateUserAccountUseCaseInput(
		String dni,
		String username,
		String password,
		String holderName,
		String iban,
		Integer balance,
		String email,
		String phone,
		String address,
		String country
	) implements UseCaseInput {}

	@Builder(setterPrefix = "with")
	public record CreateUserAccountUseCaseOutput(
		String dni,
		String username,
		String password,
		String holderName,
		String iban,
		Integer balance,
		String email,
		String phone,
		String address,
		String country
	) implements UseCaseOutput {}
}
