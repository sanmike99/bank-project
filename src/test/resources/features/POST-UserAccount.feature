@BANK
Feature: Acceptance criteria for the createUserAccount endpoint

	Background:
		Given a clean user table with default values
		Given a clean account table with default values

	@Bank @POST @POST.01.A @HappyPath
	Scenario: [POST.01.A] Create a new User and create a new Account associated to the user when both not exists
		Given a user account request with the following content:
			| dni       | username | password | email           | phone        | address        | country | iban                     | holderName | balance  | currency |
			| 99887766D | aperez   | Pwd$7890 | aperez@mail.com | +12025550123 | 5th Avenue 100 | ES      | ES1234567890123456789008 | Ana Pérez  | 12000.00 | EUR      |
		When the endpoint "createUserAccount" is requested
		Then the result code is "201 CREATED"
		And the response user account has the following contents:
			| dni       | username | password | email           | phone        | address        | country | iban                     | holderName | balance  | currency |
			| 99887766D | aperez   | Pwd$7890 | aperez@mail.com | +12025550123 | 5th Avenue 100 | ES      | ES1234567890123456789008 | Ana Pérez  | 12000.00 | EUR      |

