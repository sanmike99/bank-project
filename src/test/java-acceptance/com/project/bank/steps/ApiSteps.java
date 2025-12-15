package com.project.bank.steps;

import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.support.StepSupport;
import com.project.bank.support.World;
import com.project.bank.support.client.BankApiClient;
import feign.FeignException;
import io.cucumber.java.en.When;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

@Slf4j
public class ApiSteps extends StepSupport {

	private final BankApiClient client;

	public ApiSteps(@NotNull final World world, @NotNull final BankApiClient client) {

		super(world);
		this.client = client;
	}

	@When("the endpoint {string} is requested")
	public void theEndpointIsRequested(final String endpointName) {

		try {
			switch (endpointName) {
				case "createUserAccount" -> {
					final ResponseEntity<UserAccountDto> response =
						client.createUserAccount(this.getWorld().getUserAccountDtoRequest());

					this.getWorld().setStatusCode(response.getStatusCode());
					this.getWorld().setUserAccountDtoResponseEntity(response);
				}
				case "createAccountTransaction" -> {
					final ResponseEntity<AccountTransactionDto> response =
						client.createAccountTransaction(this.getWorld().getAccountTransactionDtoRequest());

					this.getWorld().setStatusCode(response.getStatusCode());
					this.getWorld().setAccountTransactionDtoResponseEntity(response);
				}
				case "getAccountTransactionList" -> {
					final ResponseEntity<AccountTransactionListDto> response =
						client.getAccountTransactionList(this.getWorld().getIbanAccount());

					this.getWorld().setStatusCode(response.getStatusCode());
					this.getWorld().setAccountTransactionListDtoResponseEntity(response);
				}
				default -> throw new UnsupportedOperationException(
					"Endpoint %s is not defined on step endpoints.".formatted(endpointName)
				);
			}
		} catch (final FeignException feignException) {

			log.info(feignException.toString());
			this.getWorld().setStatusCode(HttpStatusCode.valueOf(feignException.status()));
			this.getWorld().setValidationExceptions(feignException.contentUTF8());
			this.getWorld().setBankErrorResponse(this.retrieveStandardError(feignException.contentUTF8()));
		}
	}
}
