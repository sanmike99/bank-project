package com.project.bank.domain.bo;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(setterPrefix = "with")
public class UserAccountBo {

	private String id;
	private String username;
	private String password;
	private String holderName;
	private String iban;
	private Integer balance;
	private String email;
	private String phone;
	private String address;
	private String country;
}
