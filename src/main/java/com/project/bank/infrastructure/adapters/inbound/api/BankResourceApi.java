package com.project.bank.infrastructure.adapters.inbound.api;

import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/v1/bank")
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
				@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
			}),
		}
	)
	@PostMapping(
		path = "/accounts",
		produces = {"application/json"},
		consumes = {"application/json"})
	ResponseEntity<UserAccountDto> createUserAccount(
		@Parameter(name = "newUserAccountDto",
			description = "Receives the requested fields of a new **User Account**. This fields will be checked for "
				+ "for existence, if mandatory, and validation rules before persisted.") @Valid @RequestBody UserAccountDto newUserAccountDto);
}
