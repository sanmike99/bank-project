package com.project.bank.application.usecases;

import com.project.bank.application.usecaseports.UseCase;
import com.project.bank.application.usecaseports.UseCaseInput;
import com.project.bank.application.usecaseports.UseCaseOutput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseOutput;
import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.domain.serviceports.TransactionServicePort;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.Builder;

@AllArgsConstructor
public class GetAccountTransactionUseCase implements
	UseCase<GetAccountTransactionUseCaseInput, GetAccountTransactionUseCaseOutput> {

	private final AccountServicePort accountServicePort;
	private final TransactionServicePort transactionServicePort;

	@Override
	public CompletableFuture<GetAccountTransactionUseCaseOutput> execute(
		final GetAccountTransactionUseCaseInput input) {

		return CompletableFuture.completedFuture(
			null
		);
	}

	@Builder(setterPrefix = "with")
	public record GetAccountTransactionUseCaseInput(
		String iban
	) implements UseCaseInput {}

	@Builder(setterPrefix = "with")
	public record GetAccountTransactionUseCaseOutput(
		String iban,
		String username,
		BigDecimal balance,
		List<TransactionBo> transactions
	) implements UseCaseOutput {}
}
