package com.project.bank.domain.exceptions;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

@Slf4j
@Getter
@Setter
public class BankException extends RuntimeException {

	private String code;
	private String action;

	public BankException(String message) {

		super(message);
	}

	public BankException log() {

		log.error(this.toString());
		return this;
	}

	@Override
	public String toString() {

		return this.getClass().getSimpleName() + new ToStringBuilder(this, ToStringStyle.JSON_STYLE)
			.append("message", this.getMessage())
			.append("code", code)
			.append("action", action)
			.toString();
	}
}
