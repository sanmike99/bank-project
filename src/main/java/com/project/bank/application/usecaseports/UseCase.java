package com.project.bank.application.usecaseports;

import java.util.concurrent.CompletableFuture;

public interface UseCase<I extends UseCaseInput, O extends UseCaseOutput> {

	CompletableFuture<O> execute(final I input);

}
