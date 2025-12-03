package com.project.bank.domain.serviceports;

import com.project.bank.domain.bo.UserBo;

public interface UserServicePort {

	UserBo createUser(UserBo newUserBo);
}
