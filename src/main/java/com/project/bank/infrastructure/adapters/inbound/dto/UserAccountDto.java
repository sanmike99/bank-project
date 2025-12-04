package com.project.bank.infrastructure.adapters.inbound.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(setterPrefix = "with")
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserAccountDto {

	private String dni;
	private String username;
	private String password;
	private String email;
	private String phone;
	private String address;
	private String country;
	private String iban;
	private String holderName;
	private BigDecimal balance;
	private String currency;
}
