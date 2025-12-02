package com.project.bank.domain.rules;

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
	Function<T, Optional<Exception>> action;
	@Builder.Default
	private Predicate<T> precondition = request -> true;
}
