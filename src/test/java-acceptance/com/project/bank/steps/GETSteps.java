package com.project.bank.steps;

import com.project.bank.support.StepSupport;
import com.project.bank.support.World;
import io.cucumber.java.en.Given;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GETSteps extends StepSupport {

	public GETSteps(final World world) {

		super(world);
	}

	@Given("an account from which to obtain a transaction list with value {string}")
	public void anAccountFromWhichToObtainATransactionListWithValue(String iban) {

		this.getWorld().setIbanAccount(iban);
		log.info(this.getWorld().getIbanAccount());
	}
}
