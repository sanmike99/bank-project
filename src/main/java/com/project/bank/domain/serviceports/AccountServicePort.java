package com.project.bank.domain.serviceports;

import com.project.bank.domain.bo.AccountBo;

public interface AccountServicePort {

	AccountBo createAccount(AccountBo newAccountBo);
}
