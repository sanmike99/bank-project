package com.project.bank.infrastructure.adapters.inbound.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(setterPrefix = "with")
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "UserAccountDto",
	description = "Defines the structure and format of a user account data. This structure is compound by user data "
		+ "and account data. This structure has mandatory fields such as dni, iban and balance.")
public class UserAccountDto {

	@Schema(name = "dni", description = "The user identifier. Must be not null, not empty and unique.", example = "12345678X")
	private String dni;

	@Schema(name = "username", description = "The user name account.", example = "USER123")
	private String username;

	@Schema(name = "password", description = "The user password account.", example = "Password123")
	private String password;

	@Schema(name = "email", description = "The user email contact.", example = "testuser@example.com")
	private String email;

	@Schema(name = "phone", description = "The user phone contact.", example = "34600123456")
	private String phone;

	@Schema(name = "address", description = "The user principal address.", example = "Fake Street 123, Madrid")
	private String address;

	@Schema(name = "country", description = "The user residence country.", example = "Spain")
	private String country;

	@Schema(name = "iban", description = "The user iban account. Must be not null, not empty and unique.", example = "ES9121000418450200051332")
	private String iban;

	@Schema(name = "holderName", description = "The user account holder name.", example = "Holder123")
	private String holderName;

	@Schema(name = "balance", description = "The user account balance. Must be not null, not empty "
		+ "and greater or equal than 0", example = "1000")
	private BigDecimal balance;

	@Schema(name = "currency", description = "The user account currency.", example = "EUR")
	private String currency;
}
