@BANK
Feature: Acceptance criteria for the createUserAccount endpoint

	Background:
		Given a clean user table with default values
		Given a clean account table with default values

	@Bank @POST @POST.01.A @HappyPath
	Scenario: [POST.01.A] Create a new User and create a new Account associated to the user when both not exists
		Given a user account request with the following content:
			| dni       | username | password | email           | phone         | address                | country | iban                     | holderName | balance  | currency |
			| 99887766D | aperez   | Pwd$7890 | aperez@mail.com | +34 625550123 | 5th Avenue 100, Madrid | Spain   | ES1234567890123456789008 | Ana Perez  | 12000.00 | EUR      |
		When the endpoint "createUserAccount" is requested
		Then the result code is "201 CREATED"
		And the response user account has the following contents:
			| dni       | username | password | email           | phone         | address                | country | iban                     | holderName | balance  | currency |
			| 99887766D | aperez   | Pwd$7890 | aperez@mail.com | +34 625550123 | 5th Avenue 100, Madrid | Spain   | ES1234567890123456789008 | Ana Perez  | 12000.00 | EUR      |

	@Bank @POST @POST.01.B @HappyPath
	Scenario: [POST.01.B] Create a new User and create a new Account associated to the user when user already exists and account not exists
		Given a user account request with the following content:
			| dni       | username | password          | email            | phone         | address                 | country | iban                     | holderName | balance  | currency |
			| 12345678A | jdoe     | hashedPassword123 | jdoe@example.com | +34 600123456 | Mayor Street 10, Madrid | Spain   | ES1234567890123456789008 | John Doe   | 12000.00 | EUR      |
		When the endpoint "createUserAccount" is requested
		Then the result code is "201 CREATED"
		And the response user account has the following contents:
			| dni       | username | password          | email            | phone         | address                 | country | iban                     | holderName | balance  | currency |
			| 12345678A | jdoe     | hashedPassword123 | jdoe@example.com | +34 600123456 | Mayor Street 10, Madrid | Spain   | ES1234567890123456789008 | John Doe   | 12000.00 | EUR      |

	@Bank @POST @POST.02 @400
	Scenario Outline: [POST.02] Create a new User and create a new Account associated to the user with missing mandatory fields
		Given a user account request with the following content:
			| dni   | username | password | email           | phone         | address                | country | iban   | holderName | balance   | currency |
			| <dni> | aperez   | Pwd$7890 | aperez@mail.com | +34 625550123 | 5th Avenue 100, Madrid | Spain   | <iban> | Ana Perez  | <balance> | EUR      |
		When the endpoint "createUserAccount" is requested
		Then the result code is "400 BAD_REQUEST"
		And the response contains the following error:
			| code                    | message        | field   | value   |
			| MISSING_MANDATORY_FIELD | <errorMessage> | <field> | <value> |

		Examples:
			| dni       | iban                     | balance | errorMessage                   | field  | value  |
			| <null>    | ES1234567890123456789008 | 12000   | Field DNI cannot be empty.     | <null> | <null> |
			| 99887766D | <null>                   | 12000   | Field IBAN cannot be empty.    | <null> | <null> |
			| 99887766D | ES1234567890123456789008 | <null>  | Field BALANCE cannot be empty. | <null> | <null> |

	@Bank @POST @POST.03 @400
	Scenario Outline: [POST.03] Create a new User and create a new Account associated to the user with invalid fields
		Given a user account request with the following content:
			| dni   | username | password | email           | phone         | address                | country | iban   | holderName | balance   | currency |
			| <dni> | aperez   | Pwd$7890 | aperez@mail.com | +34 625550123 | 5th Avenue 100, Madrid | Spain   | <iban> | Ana Perez  | <balance> | EUR      |
		When the endpoint "createUserAccount" is requested
		Then the result code is "400 BAD_REQUEST"
		And the response contains the following error:
			| code                 | message        | field   | value   |
			| INVALID_FIELD_FORMAT | <errorMessage> | <field> | <value> |

		Examples:
			| dni         | iban                     | balance | errorMessage                                             | field  | value  |
			| INVALID_DNI | ES1234567890123456789008 | 12000   | Dni incorrect format. Must have 8 digits and one letter. | <null> | <null> |
			| 99887766D   | INVALID_IBAN             | 12000   | The IBAN field must have the correct pattern.            | <null> | <null> |
			| 99887766D   | ES1234567890123456789008 | -12000  | Balance can't be negative.                               | <null> | <null> |

	@Bank @POST @POST.04 @409
	Scenario: [POST.03] Create a new User and create a new Account associated to the user when account already exists
		Given a user account request with the following content:
			| dni       | username | password | email           | phone         | address                | country | iban                     | holderName | balance | currency |
			| 99887766D | aperez   | Pwd$7890 | aperez@mail.com | +34 625550123 | 5th Avenue 100, Madrid | Spain   | ES9121000418450200051332 | Ana Perez  | 12000   | EUR      |
		When the endpoint "createUserAccount" is requested
		Then the result code is "409 CONFLICT"
		And the response contains the following error:
			| code                   | message                                                                | field  | value  |
			| ACCOUNT_ALREADY_EXISTS | Account with IBAN ES9121000418450200051332 already exists on database. | <null> | <null> |
