package com.project.bank.domain.serviceports;

import com.project.bank.domain.bo.AccountBo;

public interface AccountServicePort {

	AccountBo getAccount(String iban);

	AccountBo createAccount(AccountBo accountBo);

	AccountBo updateAccount(AccountBo accountBo);
}
