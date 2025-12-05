package com.project.bank.application.usecases;

import com.project.bank.application.ApplicationConverters;
import com.project.bank.application.usecaseports.UseCase;
import com.project.bank.application.usecaseports.UseCaseInput;
import com.project.bank.application.usecaseports.UseCaseOutput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput;
import com.project.bank.domain.bo.AccountBo;
import com.project.bank.domain.bo.TransactionBo;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.model.TransactionType;
import com.project.bank.domain.serviceports.AccountServicePort;
import com.project.bank.domain.serviceports.TransactionServicePort;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.Builder;

@AllArgsConstructor
public class CreateAccountTransactionUseCase
	implements UseCase<CreateAccountTransactionUseCaseInput, CreateAccountTransactionUseCaseOutput> {

	private AccountServicePort accountServicePort;
	private TransactionServicePort transactionServicePort;

	@Override
	public CompletableFuture<CreateAccountTransactionUseCaseOutput> execute(
		final CreateAccountTransactionUseCaseInput input) {

		TransactionBo newTransactionBo = ApplicationConverters.to().transactionBoBuilderFrom(input).build();
		newTransactionBo.validate().throwExceptions();

		AccountBo currentAccountBo = accountServicePort.getAccount(newTransactionBo.getIbanSource());

		CreateAccountTransactionUseCaseOutput output =
			switch (newTransactionBo.getTransactionType()) {
				case TransactionType.DEPOSIT ->
					createTransactionUpdateAccountProcess(currentAccountBo, newTransactionBo,
						newTransactionBo.getTransactionType(), true);
				case TransactionType.WITHDRAW -> {
					if (currentAccountBo.getBalance().compareTo(newTransactionBo.getAmount()) < 0) {
						throw DomainExceptionsCatalog.TRANSACTION_FUNDS_EXCEPTION.doThrow();
					}
					yield createTransactionUpdateAccountProcess(currentAccountBo, newTransactionBo,
						newTransactionBo.getTransactionType(), true);
				}
				case TransactionType.TRANSFER, TransactionType.PAYMENT -> {
					if (currentAccountBo.getBalance().compareTo(newTransactionBo.getAmount()) < 0) {
						throw DomainExceptionsCatalog.TRANSACTION_FUNDS_EXCEPTION.doThrow();
					}
					AccountBo destinationAccountBo = accountServicePort.getAccount(
						newTransactionBo.getIbanDestination());

					createTransactionUpdateAccountProcess(destinationAccountBo, newTransactionBo,
						TransactionType.DEPOSIT, false);
					yield createTransactionUpdateAccountProcess(currentAccountBo, newTransactionBo,
						newTransactionBo.getTransactionType(), true);
				}
			};

		return CompletableFuture.completedFuture(output);
	}

	@Builder(setterPrefix = "with")
	public record CreateAccountTransactionUseCaseInput(
		String transactionCode,
		String ibanSource,
		BigDecimal amount,
		String currency,
		Instant transactionDate,
		String description,
		TransactionType transactionType,
		String ibanDestination
	) implements UseCaseInput {}

	@Builder(setterPrefix = "with")
	public record CreateAccountTransactionUseCaseOutput(
		String transactionCode,
		String ibanSource,
		BigDecimal amount,
		String currency,
		Instant transactionDate,
		String description,
		TransactionType transactionType,
		String ibanDestination
	) implements UseCaseOutput {}

	private CreateAccountTransactionUseCaseOutput createTransactionUpdateAccountProcess(AccountBo currentAccountBo,
																						TransactionBo newTransactionBo,
																						TransactionType transactionType,
																						boolean shouldCreateTransaction) {

		TransactionBo transactionBo = shouldCreateTransaction ?
			transactionServicePort.createTransaction(newTransactionBo) : newTransactionBo;
		AccountBo accountBo = accountServicePort.updateAccount(updateBalanceInAccount(currentAccountBo,
			transactionType, newTransactionBo.getAmount())
		);

		return ApplicationConverters.to().createAccountTransactionUseCaseOutputBuilderFrom(accountBo, transactionBo)
			.build();

	}

	private AccountBo updateBalanceInAccount(AccountBo currentAccountBo,
											 TransactionType transactionType, BigDecimal transactionAmount) {

		return AccountBo.builder()
			.withIban(currentAccountBo.getIban())
			.withDni(currentAccountBo.getDni())
			.withUsername(currentAccountBo.getUsername())
			.withHolderName(currentAccountBo.getHolderName())
			.withBalance(transactionType.equals(TransactionType.DEPOSIT) ?
				currentAccountBo.getBalance().add(transactionAmount) :
				currentAccountBo.getBalance().subtract(transactionAmount)
			)
			.withCurrency(currentAccountBo.getCurrency())
			.build();
	}
}
