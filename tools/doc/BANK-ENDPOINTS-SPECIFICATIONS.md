# API Bank

This document describes the scenarios from each endpoint and the obtained results.

## Table of Contents

- [API Bank](#api-bank)
	- [Table of Contents](#table-of-contents)
	- [POST User Account](#post-user-account)
	- [POST Account Transaction](#post-account-transaction)
	- [GET Account Transaction List](#get-account-transaction-list)

## Post User Account

### 1. [POST.01.A] *Create a new User and create a new Account associated to the user when both not exists*

Given a not existing User and a not existing Account with correct fields format must create a new User, create a new
Account and return the data

![POST.01.A](../images/POST-UA/POST.01.A.png)

### 2. [POST.01.B] *Create a new User and create a new Account associated to the user when user already exists and account not exists*

Given an existing User and a not existing Account with correct fields format must return the existing User data,
create a new Account and return the data

![POST.01.B](../images/POST-UA/POST.01.B.png)

### 3. [POST.02] *Create a new User and create a new Account associated to the user with missing mandatory fields*

Given an User and an Account data input with missing mandatory fields data must return a BankException with code and
MISSING_MANDATORY_FIELD and message "Field %s cannot be empty."

![POST.02](../images/POST-UA/POST.02.png)

### 4. [POST.03] *Create a new User and create a new Account associated to the user with invalid fields*

Given an User and an Account data input with invalid fields format must return a BankException with code and
INVALID_FIELD_FORMAT and a specific message for each field

![POST.03](../images/POST-UA/POST.03.png)

### 5. [POST.04] * Create a new User and create a new Account associated to the user when account already exists*

Given an User data input with an already existing account data must return a BankException with code and
ACCOUNT_ALREADY_EXISTS and message "Account with IBAN %s already exists on database."

![POST.04](../images/POST-UA/POST.04.png)

## Post Account Transaction

## Get Account Transaction List

### 1. [GET.01.A] *Get a Transaction list associated to an existing account*

Given an existing iban account with correct field format must return the transaction list

![GET.01.A](../images/GET-ATL/GET.01.A.png)

### 2. [GET.01.B] *Get a Transaction list associated to an existing account and there is no transactions yet*

Given an existing iban account with correct field format must return an empty transaction list when there is no
transactions associated to the account

![GET.01.B](../images/GET-ATL/GET.01.B.png)

### 3. [GET.02] *Get a Transaction list associated to an existing account with invalid fields*

Given an iban account with incorrect field format must return a BankException with the code INVALID_FIELD_FORMAT and
message "The IBAN field must have the correct pattern."

![GET.02](../images/GET-ATL/GET.02.png)

### 3. [GET.03] *Get a Transaction list with no existing account*

Given a no existing iban account with correct field format must return a BankException with the code
ACCOUNT_NOT_FOUND and message "Account with IBAN %s not found."

![GET.03](../images/GET-ATL/GET.03.png)












