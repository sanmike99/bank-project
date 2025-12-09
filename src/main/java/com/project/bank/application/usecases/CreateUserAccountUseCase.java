package com.project.bank.application.usecases;

import com.project.bank.application.ApplicationConverters;
import com.project.bank.application.usecaseports.UseCase;
import com.project.bank.application.usecaseports.UseCaseInput;
import com.project.bank.application.usecaseports.UseCaseOutput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.UserBo;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.domain.serviceports.UserServicePort;
import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.Builder;

@AllArgsConstructor
public class CreateUserAccountUseCase implements
	UseCase<CreateUserAccountUseCaseInput, CreateUserAccountUseCaseOutput> {

	private final UserServicePort userServicePort;
	private final AccountServicePort accountServicePort;

	@Override
	public CompletableFuture<CreateUserAccountUseCaseOutput> execute(final CreateUserAccountUseCaseInput input) {

		UserBo userBo = ApplicationConverters.to().userBoFrom(input);
		userBo.validate().throwExceptions();
		AccountBo accountBo = ApplicationConverters.to().accountBoFrom(input);
		accountBo.validate().throwExceptions();

		final UserBo createdUserBo = userServicePort.createUser(userBo);
		final AccountBo createdAccountBo = accountServicePort.createAccount(accountBo);

		return CompletableFuture.completedFuture(
			ApplicationConverters.to().createUserAccountUseCaseOutputFrom(createdUserBo, createdAccountBo)
		);
	}

	@Builder(setterPrefix = "with")
	public record CreateUserAccountUseCaseInput(
		String dni,
		String username,
		String password,
		String email,
		String phone,
		String address,
		String country,
		String iban,
		String holderName,
		BigDecimal balance,
		String currency
	) implements UseCaseInput {}

	@Builder(setterPrefix = "with")
	public record CreateUserAccountUseCaseOutput(
		String dni,
		String username,
		String password,
		String email,
		String phone,
		String address,
		String country,
		String iban,
		String holderName,
		BigDecimal balance,
		String currency
	) implements UseCaseOutput {}
}
