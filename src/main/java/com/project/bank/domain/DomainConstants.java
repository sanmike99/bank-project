package com.project.bank.domain;

public class DomainConstants {

	private DomainConstants() {}

	public static final String IBAN_SOURCE_FIELD_NAME = "SOURCE";
	public static final String IBAN_DESTINATION_FIELD_NAME = "DESTINATION";

	public static final String MISSING_MANDATORY_FIELD = "MISSING_MANDATORY_FIELD";
	public static final String INVALID_FIELD_FORMAT = "INVALID_FIELD_FORMAT";

	public static final String IBAN_FIELD_PATTERN = "^[A-Z]{2}[0-9]{2}[A-Z0-9]{11,30}$";
	public static final String DNI_FIELD_PATTERN = "\\d{8}[A-Z]$";
}
