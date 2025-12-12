package com.project.bank.steps;

import com.project.bank.support.DataTableToModelConverter;
import com.project.bank.support.StepSupport;
import com.project.bank.support.World;
import io.cucumber.java.en.Given;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class POSTSteps extends StepSupport {

	public POSTSteps(final World world) {

		super(world);
	}

	@Given("a user account request with the following content:")
	public void aUserAccountRequestWithTheFollowingContent(final List<Map<String, String>> dataTable) {

		this.getWorld()
			.setUserAccountDtoRequest(DataTableToModelConverter.to().userAccountDtoFrom(dataTable.getFirst()));
		log.info(this.getWorld().getUserAccountDtoRequest().toString());
	}


	@Given("an account transaction request with the following content:")
	public void anAccountTransactionRequestWithTheFollowingContent(final List<Map<String, String>> dataTable) {

		this.getWorld().setAccountTransactionDtoRequest(
			DataTableToModelConverter.to().accountTransactionDtoFrom(dataTable.getFirst()));
		log.info(this.getWorld().getAccountTransactionDtoRequest().toString());
	}
}
