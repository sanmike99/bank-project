package com.project.bank.domain;

public class DomainConstants {

	private DomainConstants() {}


	public static final String DNI_FIELD_NAME = "DNI";
	public static final String IBAN_FIELD_NAME = "IBAN";
	public static final String BALANCE_FIELD_NAME = "BALANCE";
	public static final String TRANSACTION_CODE_FIELD_NAME = "TRANSACTION_CODE";
	public static final String IBAN_SOURCE_FIELD_NAME = "IBAN_SOURCE";
	public static final String AMOUNT_FIELD_NAME = "AMOUNT";
	public static final String TRANSACTION_DATE_FIELD_NAME = "TRANSACTION_DATE";
	public static final String TRANSACTION_TYPE_FIELD_NAME = "TRANSACTION_TYPE";
	public static final String IBAN_DESTINATION_FIELD_NAME = "IBAN_DESTINATION";

	public static final String MISSING_MANDATORY_FIELD = "MISSING_MANDATORY_FIELD";
	public static final String INVALID_FIELD_FORMAT = "INVALID_FIELD_FORMAT";

	public static final String IBAN_FIELD_PATTERN = "^[A-Z]{2}[0-9]{2}[A-Z0-9]{11,30}$";
	public static final String DNI_FIELD_PATTERN = "\\d{8}[A-Z]$";

	public static final String USER_SECURITY_FIELD_NAME = "USER";
	public static final String ADMIN_SECURITY_FIELD_NAME = "ADMIN";
}
