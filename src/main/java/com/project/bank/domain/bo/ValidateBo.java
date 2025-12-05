package com.project.bank.domain.bo;

import com.project.bank.domain.exceptions.BankException;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.exceptions.ValidationExceptions;
import com.project.bank.domain.rules.Rule;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class ValidateBo<T extends ValidateBo<T>> {

	private List<BankException> exceptions;

	public abstract List<Rule<T>> generateValidationRules();

	@SuppressWarnings("unchecked")
	public T validate() {

		T self = (T) this;
		this.exceptions = this.generateValidationRules().stream()
			.filter(rule -> {
				log.debug("Validating rule {}", rule);
				return true;
			})
			.filter(rule -> rule.getPrecondition().test(self))
			.map(rule -> rule.getAction().apply(self).orElse(null))
			.filter(Objects::nonNull)
			.collect(Collectors.toList());

		return self;
	}

	public void throwExceptions() {

		if (Objects.nonNull(this.exceptions) && !this.exceptions.isEmpty()) {
			throw DomainExceptionsCatalog.VALIDATION_FIELD_EXCEPTIONS.doThrow(
				ValidationExceptions.builder().withExceptions(this.exceptions).build()
			);
		}
	}
}
