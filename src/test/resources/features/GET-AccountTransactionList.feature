@BANK
Feature: Acceptance criteria for the getAccountTransactionList endpoint

	Background:
		Given a clean account table with default values
		Given a clean transaction table with default values

	@Bank @GET @GET.01.A @HappyPath
	Scenario: [GET.01.A] Get a Transaction list associated to an existing account
		Given an account from which to obtain a transaction list with value "ES9121000418450200051332"
		When the endpoint "getAccountTransactionList" is requested
		Then the result code is "200 OK"
		And the response account transaction list has the following account contents:
			| iban                     | username | balance |
			| ES9121000418450200051332 | jdoe     | 1500.75 |
		And the response account transaction list has the following transaction contents:
			| transactionCode   | ibanSource               | amount | currency | transactionDate      | description                  | transactionType | ibanDestination          |
			| TRF-20251204-0001 | ES9121000418450200051332 | 250.75 | EUR      | 2025-12-04T15:37:00Z | Monthly payroll payment      | TRANSFER        | ES7620770024003102575766 |
			| DEP-20251204-0002 | ES9121000418450200051332 | 1000.0 | EUR      | 2025-12-04T15:40:00Z | Initial deposit into account | DEPOSIT         | <null>                   |

	@Bank @GET @GET.01.B @HappyPath
	Scenario: [GET.01.B] Get a Transaction list associated to an existing account and there is no transactions yet
		Given an account from which to obtain a transaction list with value "ES7620770024003102575766"
		When the endpoint "getAccountTransactionList" is requested
		Then the result code is "200 OK"
		And the response account transaction list has the following account contents:
			| iban                     | username | balance |
			| ES7620770024003102575766 | asmith   | 250.0   |
		And the response account transaction list has the following transaction contents:
			| transactionCode | ibanSource | amount | currency | transactionDate | description | transactionType | ibanDestination |

	@Bank @GET @GET.02 @400
	Scenario: [GET.02] Get a Transaction list associated to an existing account with invalid fields
		Given an account from which to obtain a transaction list with value "INVALID_IBAN"
		When the endpoint "getAccountTransactionList" is requested
		Then the result code is "400 BAD_REQUEST"
		And the response contains the following error:
			| code                 | message                                       | field  | value  |
			| INVALID_FIELD_FORMAT | The IBAN field must have the correct pattern. | <null> | <null> |

	@Bank @GET @GET.03 @404
	Scenario: [GET.03]  Get a Transaction list with no existing account
		Given an account from which to obtain a transaction list with value "ES1234567890123456789008"
		When the endpoint "getAccountTransactionList" is requested
		Then the result code is "404 NOT_FOUND"
		And the response contains the following error:
			| code              | message                                               | field  | value  |
			| ACCOUNT_NOT_FOUND | Account with IBAN ES1234567890123456789008 not found. | <null> | <null> |
