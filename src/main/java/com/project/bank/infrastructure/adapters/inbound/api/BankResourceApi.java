package com.project.bank.infrastructure.adapters.inbound.api;

import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorResponse;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

public interface BankResourceApi {

	@Operation(
		operationId = "createUserAccount",
		summary = "Create a new User Account with the data requested",
		description = "This endpoint is used to create a new instance of **User Account** from a set of mandatory and "
			+ "optional fields, and also some validations of this fields. By now, the field **Balance** must be not "
			+ "null and not negative.",
		responses = {
			@ApiResponse(responseCode = "201", description = "New **User Account** created successfully.", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = UserAccountDto.class))
			}),
			@ApiResponse(responseCode = "409", description = "Conflict on the state of the User Account.", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = BankErrorResponse.class))
			}),
		}
	)
	UserAccountDto createUserAccount(
		@Parameter(name = "newUserAccountDto",
			description = "Receives the requested fields of a new **User Account**. This fields will be checked for "
				+ "for existence, if mandatory, and validation rules before persisted.") UserAccountDto newUserAccountDto);

	@Operation(
		operationId = "createAccountTransaction",
		summary = "Create a new Account Transaction with the data requested",
		description = "This endpoint is used to create a new instance of **Account Transaction** from a set of "
			+ "mandatory and optional fields, and also some validations of this fields. By now, fields such as "
			+ "**UserId** and **Iban** must be not null. The field **Amount** must be not null and not negative.",
		responses = {
			@ApiResponse(responseCode = "201", description = "New **Account Transaction** created successfully.",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = UserAccountDto.class))
				})
		}
	)
	AccountTransactionDto createAccountTransaction(
		@Parameter(name = "newAccountTransactionDto",
			description = "Receives the requested fields of a new **Account Transaction**. This fields will be "
				+ "checked for for existence, if mandatory, and validation rules before persisted.")
		AccountTransactionDto newAccountTransactionDto);

}
