package com.project.bank.infrastructure.exceptions;

import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.exceptions.E;

public class InfrastructureExceptionsCatalog {

	private InfrastructureExceptionsCatalog() {}

	public static final E MISSING_MANDATORY_FIELD = new E(DomainExceptionsCatalog.MISSING_MANDATORY_FIELD,
		"Field %s cannot be empty.");
	public static final E ACCOUNT_NOT_FOUND = new E("ACCOUNT_NOT_FOUND", "Account with IBAN %s not found.");
	public static final E ACCOUNT_ALREADY_EXISTS = new E("ACCOUNT_ALREADY_EXISTS",
		"Account with IBAN %s already exists on database.");
	public static final E TRANSACTION_ALREADY_EXISTS = new E("TRANSACTION_ALREADY_EXISTS",
		"Transaction code already exists.");
}
