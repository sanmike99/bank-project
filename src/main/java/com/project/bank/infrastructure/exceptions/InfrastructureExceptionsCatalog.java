package com.project.bank.infrastructure.exceptions;

import com.project.bank.domain.exceptions.E;

public class InfrastructureExceptionsCatalog {

	private InfrastructureExceptionsCatalog() {}

	public static E ACCOUNT_NOT_FOUND = new E("ACCOUNT_NOT_FOUND", "Account with IBAN %s not found");
}
