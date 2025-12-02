package com.project.bank.infrastructure.adapters.inbound.validators;

import com.project.bank.domain.rules.Rule;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class Validator<T> {

	private T dto;
	private List<Rule<T>> rules = new ArrayList<>();
	private List<Exception> exceptions = new ArrayList<>();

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
			throw new RuntimeException(this.exceptions.toString());
		}
	}

	public Validator<T> withRules(List<Rule<T>> dtoRules) {

		Integer[] empIds = {1, 2, 3, 4};

		List<Integer> employees = Stream.of(empIds)
			.filter(i -> i > 0)
			.toList();

		System.out.println(employees);
		this.rules.addAll(dtoRules);
		return this;
	}
}
