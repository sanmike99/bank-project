package com.project.bank.domain.serviceports;

import com.project.bank.domain.bo.UserAccountBo;

public interface UserAccountPort {

	UserAccountBo createUserAccount(UserAccountBo newUserAccountBo);
}
