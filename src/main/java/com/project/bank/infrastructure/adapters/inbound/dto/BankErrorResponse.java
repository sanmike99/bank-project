package com.project.bank.infrastructure.adapters.inbound.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "BankErrorResponse",
	description = "Response in case of error with a list of errors detected. "
		+ "On validations the list of errors may have more than one entry.")
public class BankErrorResponse {

	@Schema(name = "errors", description = "List of errors detected.")
	@Builder.Default
	private List<@Valid BankErrorInstance> errors = new ArrayList<>();
}
