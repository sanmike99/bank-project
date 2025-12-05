package com.project.bank.domain.rules;

import com.project.bank.domain.exceptions.BankException;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder(setterPrefix = "with")
public class Rule<T> {

	private String name;
	@NonNull
	Function<T, Optional<BankException>> action;
	@Builder.Default
	private Predicate<T> precondition = request -> true;
}
