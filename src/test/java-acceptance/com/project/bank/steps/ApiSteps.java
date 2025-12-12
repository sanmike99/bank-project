package com.project.bank.steps;

import com.project.bank.support.StepSupport;
import com.project.bank.support.World;
import com.project.bank.support.client.BankApiClient;
import jakarta.validation.constraints.NotNull;

public class ApiSteps extends StepSupport {

	private final BankApiClient client;

	public ApiSteps(@NotNull final World world, @NotNull final BankApiClient client) {

		super(world);
		this.client = client;
	}
}
