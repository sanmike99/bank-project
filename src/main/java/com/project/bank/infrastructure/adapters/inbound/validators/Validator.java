package com.project.bank.infrastructure.adapters.inbound.validators;

import com.project.bank.domain.exceptions.BankException;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.exceptions.ValidationExceptions;
import com.project.bank.domain.rules.Rule;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Validator<T> {

	private T dto;
	private List<Rule<T>> rules = new ArrayList<>();
	private List<BankException> exceptions = new ArrayList<>();

	public Validator(T dto) {

		this.dto = dto;
	}

	public static <T> Validator<T> of(T dto) {

		return new Validator<>(dto);
	}

	public Validator<T> validate() {

		this.exceptions = this.rules.stream()
			.filter(rule -> rule.getPrecondition().test(dto))
			.map(rule -> rule.getAction().apply(dto).orElse(null))
			.filter(Objects::nonNull)
			.toList();
		return this;
	}

	public void throwExceptions() {

		if (!this.exceptions.isEmpty()) {
			throw DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.doThrow(
				ValidationExceptions.builder().withExceptions(this.exceptions).build()
			);
		}
	}

	public Validator<T> withRules(List<Rule<T>> dtoRules) {

		this.rules.addAll(dtoRules);
		return this;
	}
}
