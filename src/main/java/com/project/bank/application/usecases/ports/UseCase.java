package com.project.bank.application.usecases.ports;

import java.util.concurrent.CompletableFuture;

public interface UseCase<I extends UseCaseInput, O extends UseCaseOutput> {

	CompletableFuture<O> execute(final I input);

}
