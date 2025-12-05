package com.project.bank.domain.exceptions;

public class DomainExceptionsCatalog {

	private DomainExceptionsCatalog() {}

	public static final E VALIDATION_FIELD_EXCEPTIONS = new E("VALIDATION_FIELD_EXCEPTIONS",
		"Validation field exceptions");
	public static final E DNI_FIELD_EXCEPTION = new E("DNI_FIELD_EXCEPTIONS",
		"Dni incorrect format. Must have 8 digits and one letter.");
	public static final E IBAN_FIELD_EXCEPTION = new E("IBAN_FIELD_EXCEPTIONS",
		"The %s iban must have the correct pattern.");
	public static final E BALANCE_FIELD_EXCEPTION = new E("BALANCE_FIELD_EXCEPTIONS",
		"Balance can't be negative.");
	public static final E AMOUNT_FIELD_EXCEPTION = new E("BALANCE_FIELD_EXCEPTIONS",
		"The operation amount must be greater than 0.");
}
