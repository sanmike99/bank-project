# API Bank

This document describes the scenarios from each endpoint and the obtained results.

## Table of Contents

- [API Bank](#api-bank)
    - [Table of Contents](#table-of-contents)
    - [POST User Account](#post-user-account)
    - [POST Account Transaction](#post-account-transaction)
    - [GET Account Transaction List](#get-account-transaction-list)

## Post User Account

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












