package com.project.bank.domain.exceptions;

public class DomainExceptionsCatalog {

	private DomainExceptionsCatalog() {}

	public static final String MISSING_MANDATORY_FIELD = "MISSING_MANDATORY_FIELD";
	public static final String INVALID_FIELD_FORMAT = "INVALID_FIELD_FORMAT";

	public static final E VALIDATION_FIELD_EXCEPTIONS = new E("VALIDATION_FIELD_EXCEPTIONS",
		"Validation field exceptions");
	public static final E DNI_FIELD_EXCEPTION = new E(INVALID_FIELD_FORMAT,
		"Dni incorrect format. Must have 8 digits and one letter.");
	public static final E IBAN_FIELD_EXCEPTION = new E(INVALID_FIELD_FORMAT,
		"The %s iban must have the correct pattern.");
	public static final E BALANCE_FIELD_EXCEPTION = new E(INVALID_FIELD_FORMAT,
		"Balance can't be negative.");
	public static final E AMOUNT_FIELD_EXCEPTION = new E(INVALID_FIELD_FORMAT,
		"The operation amount must be greater than 0.");

	public static final E TRANSACTION_FUNDS_EXCEPTION = new E("TRANSACTION_FUNDS_EXCEPTION",
		"Cannot complete transaction. Insufficient funds.");
	public static final E IBAN_DESTINATION_MANDATORY_FIELD_EXCEPTION = new E(MISSING_MANDATORY_FIELD,
		"IBAN DESTINATION is required when TRANSFER or PAYMENT operation.");
}
