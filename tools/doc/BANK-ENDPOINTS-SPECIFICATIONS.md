# API Bank

This document describes the scenarios from each endpoint and the obtained results.

## Table of Contents

- [API Bank](#api-bank)
	- [Table of Contents](#table-of-contents)
	- [POST User Account](#post-user-account)
	- [POST Account Transaction](#post-account-transaction)
	- [GET Account Transaction List](#get-account-transaction-list)

## Post User Account

### 1.A [POST.01.A] *Create a new User and create a new Account associated to the user when both not exists*

Given a not existing User and a not existing Account with correct fields format must create a new User, create a new
Account and return the data

![POST.01.A](../images/POST-UA/POST.01.A.png)

### 1.B [POST.01.B] *Create a new User and create a new Account associated to the user when user already exists and account not exists*

Given an existing User and a not existing Account with correct fields format must return the existing User data,
create a new Account and return the data

![POST.01.B](../images/POST-UA/POST.01.B.png)

### 2. [POST.02] *Create a new User and create a new Account associated to the user with missing mandatory fields*

Given an User and an Account data input with missing mandatory fields data must return a BankException with code
MISSING_MANDATORY_FIELD and message "Field %s cannot be empty."

![POST.02](../images/POST-UA/POST.02.png)

### 3. [POST.03] *Create a new User and create a new Account associated to the user with invalid fields*

Given an User and an Account data input with invalid fields format must return a BankException with code
INVALID_FIELD_FORMAT and a specific message for each field

![POST.03](../images/POST-UA/POST.03.png)

### 4. [POST.04] *Create a new User and create a new Account associated to the user when account already exists*

Given an User data input with an already existing account data must return a BankException with code
ACCOUNT_ALREADY_EXISTS and message "Account with IBAN %s already exists on database."

![POST.04](../images/POST-UA/POST.04.png)

## Post Account Transaction

### 1.A [POST.01.A] *Create a new Transaction associated to an existing source account when transaction not exists and destination account is not required*

Given an Account Transaction data input with an existing source account and a no existing transaction when the transaction type not requires
destination account data must create the transaction updating the source account

![POST.01.A](../images/POST-AT/POST.01.A.png)

### 1.B [POST.01.B] *Create a new Transaction associated to an existing source account when transaction not exists and destination account exists and is required*

Given an Account Transaction data input with an existing source account and a no existing transaction when the transaction type requires
an existing destination account must create the transaction updating both accounts

![POST.01.B](../images/POST-AT/POST.01.B.png)

### 2. [POST.02] *Create a new Transaction associated to an existing source account with missing mandatory fields*

Given an Account Transaction data input with missing mandatory fields data must return a BankException with code
INVALID_FIELD_FORMAT and a specific message for each field

![POST.02](../images/POST-AT/POST.02.png)

### 3. [POST.03] *Create a new Transaction associated to an existing source account with invalid fields*

Given an Account Transaction data input with invalid fields format must return a BankException with code
INVALID_FIELD_FORMAT and a specific message for each field

![POST.03](../images/POST-AT/POST.03.png)

### 4. [POST.04] *Create a new Transaction associated to an existing source account with insufficient funds*

Given a Transaction data input with an existing iban account source when the transaction type is [WITHDRAW, TRANSFER, PAYMENT]
and the iban account destination exists when required must return a BankException with code
TRANSACTION_FUNDS_EXCEPTION and message "Cannot complete transaction. Insufficient funds."

![POST.04](../images/POST-AT/POST.04.png)

### 5. [POST.05] *Create a new Transaction with no existing source or destination accounts*

Given a Transaction data input with no existing iban account source or destination must return a BankException with code
ACCOUNT_NOT_FOUND and message "Account with IBAN %s not found."

![POST.05](../images/POST-AT/POST.05.png)

### 6. [POST.06] *Create a new Transaction associated to an existing source account when transaction already exists*

Given an existing Transaction data input must return a BankException with code
TRANSACTION_ALREADY_EXISTS and message "Transaction code already exists."

![POST.06](../images/POST-AT/POST.06.png)

## Get Account Transaction List

### 1.A [GET.01.A] *Get a Transaction list associated to an existing account*

Given an existing iban account with correct field format must return the transaction list

![GET.01.A](../images/GET-ATL/GET.01.A.png)

### 1.B [GET.01.B] *Get a Transaction list associated to an existing account and there is no transactions yet*

Given an existing iban account with correct field format must return an empty transaction list when there is no
transactions associated to the account

![GET.01.B](../images/GET-ATL/GET.01.B.png)

### 2. [GET.02] *Get a Transaction list associated to an existing account with invalid fields*

Given an iban account with incorrect field format must return a BankException with the code INVALID_FIELD_FORMAT and
message "The IBAN field must have the correct pattern."

![GET.02](../images/GET-ATL/GET.02.png)

### 3. [GET.03] *Get a Transaction list with no existing account*

Given a no existing iban account with correct field format must return a BankException with the code
ACCOUNT_NOT_FOUND and message "Account with IBAN %s not found."

![GET.03](../images/GET-ATL/GET.03.png)












