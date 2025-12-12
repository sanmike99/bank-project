package com.project.bank.support;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatusCode;

public class StepSupport {

	protected final World world;

	public StepSupport(@NotNull final World world) {

		this.world = world;
	}

	protected World getWorld() {

		return this.world;
	}

	protected BankErrorResponse retrieveStandardError(final String feignExceptionContent) {

		try {
			ObjectMapper mapper = new ObjectMapper();
			mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

			return mapper.readValue(feignExceptionContent, BankErrorResponse.class);
		} catch (Exception e) {
			throw new RuntimeException("Request failed with status: %s - %s".formatted(
				HttpStatusCode.valueOf(this.getWorld().getStatusCode().value()).toString()
				, feignExceptionContent
			));
		}
	}
}
