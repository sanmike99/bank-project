@BANK
Feature: Acceptance criteria for the createUserAccount endpoint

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
			| WIT-20260202-0004 | 150    | 2026-02-02T10:15:30Z | Withdrawing money for dinner | WITHDRAW        | 1350.75         |

