package com.project.bank.domain.exceptions;

import java.util.MissingFormatArgumentException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Getter
@AllArgsConstructor
public class E {

	private String code;
	private String message;

	private String getMessage(Object... args) {

		try {
			return this.message.formatted(args);
		} catch (final MissingFormatArgumentException missingArgument) {
			log.info("Exception creation has missing arguments defined on message pattern.");
			return this.message;
		}
	}

	public BankException doThrow(final Object... arguments) {

		BankException exception = new BankException(this.getMessage(arguments));
		exception.setCode(this.code);
		return exception.log();
	}

	public BankException doThrow(final ValidationExceptions validationException, final Object... arguments) {

		BankException exception = new BankException(this.getMessage(arguments), validationException);
		exception.setCode(this.code);
		return exception.log();
	}
}
