package com.project.bank.infrastructure.adapters.inbound.api;

import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorResponse;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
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
			@ApiResponse(responseCode = "400", description = "The requested data of the **User Account** has "
				+ "invalid or incompleted fields. The response will be a BankErrorResponse, "
				+ "including a BankErrorInstance for each field that failed existence or validation.",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = BankErrorResponse.class))
				}),
			@ApiResponse(responseCode = "409", description = "Conflict on the state of the **User Account**.",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = BankErrorResponse.class))
				})
		}
	)
	UserAccountDto createUserAccount(
		@RequestBody(description = "Receives the requested fields of a new **User Account**. "
			+ "This fields will be checked for existence, if mandatory, and validation rules before persisted.")
		UserAccountDto newUserAccountDto);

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
				}),
			@ApiResponse(responseCode = "400", description = "The requested data of the **Account Transaction** has "
				+ "invalid or incompleted fields. The response will be a BankErrorResponse, "
				+ "including a BankErrorInstance for each field that failed existence or validation.",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = BankErrorResponse.class))
				}),
			@ApiResponse(responseCode = "404", description = "The provided source or destination iban "
				+ "**Account Transaction** not exists in the repository.",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = BankErrorResponse.class))
				}),
			@ApiResponse(responseCode = "409", description = "Conflict on the state of the **Account Transaction**.",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = BankErrorResponse.class))
				})
		}
	)
	AccountTransactionDto createAccountTransaction(
		@RequestBody(description = "Receives the requested fields of a new **Account Transaction**. "
			+ "This fields will be checked for existence, if mandatory, and validation rules before persisted.")
		AccountTransactionDto newAccountTransactionDto);

	@Operation(
		operationId = "getAccountTransactionList",
		summary = "Get the Transaction List from an Account with the data requested",
		description = "This endpoint is used to get a list of **Account Transaction List** from mandatory Iban field, "
			+ "which also has validations. By now, fields **Iban** must be not null and accomplish the correct pattern",
		responses = {
			@ApiResponse(responseCode = "200", description = "Got **Account Transaction List** successfully.",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = AccountTransactionListDto.class))
				}),
			@ApiResponse(responseCode = "400", description = "The requested data of the **Account Transaction List** "
				+ "has invalid or incompleted fields. The response will be a BankErrorResponse, "
				+ "including a BankErrorInstance for each field that failed existence or validation.",
				content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = BankErrorResponse.class))
				}),
			@ApiResponse(responseCode = "404", description = "The User Account not exists.", content = {
				@Content(mediaType = "application/json", schema = @Schema(implementation = BankErrorResponse.class))
			}),
		}
	)
	AccountTransactionListDto getAccountTransactionList(
		@Parameter(name = "accountIban",
			description = "Receives the requested Iban field of an existing **Account** in order to get this account "
				+ "**Transactions**. This field will be checked for existence, if mandatory, and validation rules "
				+ "before being searched in the repository.")
		String accountIban);

}
