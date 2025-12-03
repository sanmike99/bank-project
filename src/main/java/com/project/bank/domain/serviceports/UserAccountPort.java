package com.project.bank.domain.serviceports;

import com.project.bank.domain.bo.AccountBo;

public interface UserAccountPort {

	AccountBo createUserAccount(AccountBo newAccountBo);
}
