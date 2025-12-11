package com.project.bank.infrastructure.adapters.inbound.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "BankErrorInstance", description = "Response for a single error.")
public class BankErrorInstance {

	@Schema(name = "code", description = "The error code identifier.", example = "TRANSACTION_FUNDS_EXCEPTION")
	private String code;

	@Schema(name = "message", description = "The error message.",
		example = "Cannot complete transaction. Insufficient funds.")
	private String message;

	@Schema(name = "field", description = "The field where has occur the error.", example = "Amount")
	private String field;

	@Schema(name = "value", description = "The value of the field that has the error.", example = "10000")
	private String value;
}
