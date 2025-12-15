@BANK
Feature: Acceptance criteria for the createAccountTransaction endpoint

	Background:
		Given a clean account table with default values
		Given a clean transaction table with default values

	@Bank @POST @POST.01.A @HappyPath
	Scenario Outline: [POST.01.A] Create a new Transaction associated to an existing source account when transaction not exists and destination account is not required
		Given an account transaction request with the following content:
			| transactionCode   | ibanSource               | amount   | currency | transactionDate   | description   | transactionType   | ibanDestination |
			| <transactionCode> | ES9121000418450200051332 | <amount> | EUR      | <transactionDate> | <description> | <transactionType> | <null>          |
		When the endpoint "createAccountTransaction" is requested
		Then the result code is "201 CREATED"
		And the response account transaction has the following contents:
			| transactionCode   | ibanSource               | amount            | currency | transactionDate   | description   | transactionType   | ibanDestination |
			| <transactionCode> | ES9121000418450200051332 | <expectedBalance> | EUR      | <transactionDate> | <description> | <transactionType> | <null>          |

		Examples:
			| transactionCode   | amount | transactionDate      | description                  | transactionType | expectedBalance |
			| DEP-20260101-0003 | 150    | 2026-01-01T10:15:30Z | Savings deposit              | DEPOSIT         | 1650.75         |
			| WIT-20260101-0004 | 150    | 2026-01-01T10:15:30Z | Withdrawing money for dinner | WITHDRAW        | 1350.75         |

	@Bank @POST @POST.01.B @HappyPath
	Scenario Outline: [POST.01.B] Create a new Transaction associated to an existing source account when transaction not exists and destination account exists and is required
		Given an account transaction request with the following content:
			| transactionCode   | ibanSource               | amount   | currency | transactionDate   | description   | transactionType   | ibanDestination          |
			| <transactionCode> | ES9121000418450200051332 | <amount> | EUR      | <transactionDate> | <description> | <transactionType> | ES7620770024003102575766 |
		When the endpoint "createAccountTransaction" is requested
		Then the result code is "201 CREATED"
		And the response account transaction has the following contents:
			| transactionCode   | ibanSource               | amount            | currency | transactionDate   | description   | transactionType   | ibanDestination          |
			| <transactionCode> | ES9121000418450200051332 | <expectedBalance> | EUR      | <transactionDate> | <description> | <transactionType> | ES7620770024003102575766 |

		Examples:
			| transactionCode   | amount | transactionDate      | description   | transactionType | expectedBalance |
			| TRF-20260101-0003 | 150    | 2026-01-01T10:15:30Z | Rent transfer | TRANSFER        | 1350.75         |
			| PAY-20260202-0004 | 150    | 2026-02-02T10:15:30Z | Debt payment  | PAYMENT         | 1350.75         |

	@Bank @POST @POST.02 @400
	Scenario Outline: [POST.02] Create a new Transaction associated to an existing source account with missing mandatory fields
		Given an account transaction request with the following content:
			| transactionCode   | ibanSource   | amount   | currency | transactionDate   | description   | transactionType   | ibanDestination   |
			| <transactionCode> | <ibanSource> | <amount> | EUR      | <transactionDate> | <description> | <transactionType> | <ibanDestination> |
		When the endpoint "createAccountTransaction" is requested
		Then the result code is "400 BAD_REQUEST"
		And the response contains the following error:
			| code                    | message        | field   | value   |
			| MISSING_MANDATORY_FIELD | <errorMessage> | <field> | <value> |

		Examples:
			| transactionCode   | ibanSource               | amount | transactionDate      | description                  | transactionType | ibanDestination          | errorMessage                                                     | field  | value  |
			| <null>            | ES9121000418450200051332 | 150    | 2026-01-01T10:15:30Z | Savings deposit              | DEPOSIT         | <null>                   | Field TRANSACTION_CODE cannot be empty.                          | <null> | <null> |
			| PAY-20260101-0004 | <null>                   | 150    | 2026-01-01T10:15:30Z | Debt payment                 | PAYMENT         | ES7620770024003102575766 | Field IBAN_SOURCE cannot be empty.                               | <null> | <null> |
			| WIT-20260101-0005 | ES9121000418450200051332 | <null> | 2026-01-01T10:15:30Z | Withdrawing money for dinner | WITHDRAW        | <null>                   | Field AMOUNT cannot be empty.                                    | <null> | <null> |
			| DEP-20260101-0006 | ES9121000418450200051332 | 150    | <null>               | Savings deposit              | DEPOSIT         | <null>                   | Field TRANSACTION_DATE cannot be empty.                          | <null> | <null> |
			| TRF-20260101-0007 | ES9121000418450200051332 | 150    | 2026-01-01T10:15:30Z | Rent transfer                | <null>          | ES7620770024003102575766 | Field TRANSACTION_TYPE cannot be empty.                          | <null> | <null> |
			| PAY-20260101-0008 | ES9121000418450200051332 | 150    | 2026-01-01T10:15:30Z | Debt payment                 | PAYMENT         | <null>                   | IBAN DESTINATION is required when TRANSFER or PAYMENT operation. | <null> | <null> |

	@Bank @POST @POST.03 @400
	Scenario Outline: [POST.03] Create a new Transaction associated to an existing source account with invalid fields
		Given an account transaction request with the following content:
			| transactionCode   | ibanSource   | amount   | currency | transactionDate   | description   | transactionType   | ibanDestination   |
			| <transactionCode> | <ibanSource> | <amount> | EUR      | <transactionDate> | <description> | <transactionType> | <ibanDestination> |
		When the endpoint "createAccountTransaction" is requested
		Then the result code is "400 BAD_REQUEST"
		And the response contains the following error:
			| code                 | message        | field   | value   |
			| INVALID_FIELD_FORMAT | <errorMessage> | <field> | <value> |

		Examples:
			| transactionCode   | ibanSource               | amount | transactionDate      | description                  | transactionType | ibanDestination | errorMessage                                              | field  | value  |
			| DEP-20260101-0003 | INVALID_IBAN             | 150    | 2026-01-01T10:15:30Z | Savings deposit              | DEPOSIT         | <null>          | The IBAN_SOURCE field must have the correct pattern.      | <null> | <null> |
			| PAY-20260101-0004 | ES9121000418450200051332 | 150    | 2026-01-01T10:15:30Z | Debt payment                 | PAYMENT         | INVALID_IBAN    | The IBAN_DESTINATION field must have the correct pattern. | <null> | <null> |
			| WIT-20260101-0005 | ES9121000418450200051332 | -150   | 2026-01-01T10:15:30Z | Withdrawing money for dinner | WITHDRAW        | <null>          | The operation amount must be greater than 0.              | <null> | <null> |

	@Bank @POST @POST.04 @400
	Scenario Outline: [POST.04] Create a new Transaction associated to an existing source account with insufficient funds
		Given an account transaction request with the following content:
			| transactionCode   | ibanSource   | amount   | currency | transactionDate   | description   | transactionType   | ibanDestination   |
			| <transactionCode> | <ibanSource> | <amount> | EUR      | <transactionDate> | <description> | <transactionType> | <ibanDestination> |
		When the endpoint "createAccountTransaction" is requested
		Then the result code is "400 BAD_REQUEST"
		And the response contains the following error:
			| code                        | message                                          | field  | value  |
			| TRANSACTION_FUNDS_EXCEPTION | Cannot complete transaction. Insufficient funds. | <null> | <null> |

		Examples:
			| transactionCode   | ibanSource               | amount | transactionDate      | description                  | transactionType | ibanDestination          |
			| TRF-20260101-0003 | ES9121000418450200051332 | 150000 | 2026-01-01T10:15:30Z | Rent transfer                | TRANSFER        | ES7620770024003102575766 |
			| PAY-20260101-0004 | ES9121000418450200051332 | 150000 | 2026-01-01T10:15:30Z | Debt payment                 | PAYMENT         | ES7620770024003102575766 |
			| WIT-20260101-0005 | ES9121000418450200051332 | 150000 | 2026-01-01T10:15:30Z | Withdrawing money for dinner | WITHDRAW        | <null>                   |

	@Bank @POST @POST.05 @404
	Scenario Outline: [POST.05] Create a new Transaction with no existing source or destination accounts
		Given an account transaction request with the following content:
			| transactionCode   | ibanSource   | amount | currency | transactionDate   | description   | transactionType   | ibanDestination   |
			| <transactionCode> | <ibanSource> | 150    | EUR      | <transactionDate> | <description> | <transactionType> | <ibanDestination> |
		When the endpoint "createAccountTransaction" is requested
		Then the result code is "404 NOT_FOUND"
		And the response contains the following error:
			| code              | message                                               | field  | value  |
			| ACCOUNT_NOT_FOUND | Account with IBAN ES1234567890123456789008 not found. | <null> | <null> |

		Examples:
			| transactionCode   | ibanSource               | transactionDate      | description                  | transactionType | ibanDestination          |
			| WIT-20260101-0003 | ES1234567890123456789008 | 2026-01-01T10:15:30Z | Withdrawing money for dinner | WITHDRAW        | <null>                   |
			| PAY-20260101-0004 | ES9121000418450200051332 | 2026-01-01T10:15:30Z | Debt payment                 | PAYMENT         | ES1234567890123456789008 |

	@Bank @POST @POST.06 @409
	Scenario: [POST.06]  Create a new Transaction associated to an existing source account when transaction already exists
		Given an account transaction request with the following content:
			| transactionCode   | ibanSource               | amount | currency | transactionDate      | description             | transactionType | ibanDestination          |
			| TRF-20251204-0001 | ES9121000418450200051332 | 250.75 | EUR      | 2025-12-04T15:37:00Z | Monthly payroll payment | TRANSFER        | ES7620770024003102575766 |
		When the endpoint "createAccountTransaction" is requested
		Then the result code is "409 CONFLICT"
		And the response contains the following error:
			| code                       | message                          | field  | value  |
			| TRANSACTION_ALREADY_EXISTS | Transaction code already exists. | <null> | <null> |
