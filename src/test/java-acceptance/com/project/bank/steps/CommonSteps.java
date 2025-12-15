package com.project.bank.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.project.bank.domain.model.TransactionType;
import com.project.bank.infrastructure.adapters.inbound.dto.BankErrorResponse;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.AccountEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.TransactionEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.AccountRepository;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.TransactionRepository;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.UserRepository;
import com.project.bank.support.StepSupport;
import com.project.bank.support.World;
import com.project.bank.support.validators.DtoValidator;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Assertions;

public class CommonSteps extends StepSupport {

	private final UserRepository userRepository;
	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;

	public CommonSteps(final World world, final UserRepository userRepository,
					   final AccountRepository accountRepository, final TransactionRepository transactionRepository) {

		super(world);
		this.userRepository = userRepository;
		this.accountRepository = accountRepository;
		this.transactionRepository = transactionRepository;
	}

	@Given("a clean user table with default values")
	public void aCleanUserTableWithDefaultValues() {

		this.userRepository.deleteAll();
		this.saveDefaultUsers();
	}

	@Given("a clean account table with default values")
	public void aCleanAccountTableWithDefaultValues() {

		this.accountRepository.deleteAll();
		this.saveDefaultAccounts();
	}

	@Given("a clean transaction table with default values")
	public void aCleanTransactionTableWithDefaultValues() {

		this.transactionRepository.deleteAll();
		this.saveDefaultTransactions();
	}

	@Then("the result code is {string}")
	public void theResultCodeIs(String statusCode) {

		assertEquals(statusCode, this.getWorld().getStatusCode().toString());
	}

	@And("the response user account has the following contents:")
	public void theResponseUserAccountHasTheFollowingContents(final List<Map<String, String>> dataTable) {

		assertNotNull(this.getWorld().getUserAccountDtoResponseEntity().getBody());
		DtoValidator.to().validate(dataTable.getFirst(), this.getWorld().getUserAccountDtoResponseEntity().getBody());
	}

	@And("the response account transaction has the following contents:")
	public void theResponseAccountTransactionHasTheFollowingContents(final List<Map<String, String>> dataTable) {

		assertNotNull(this.getWorld().getAccountTransactionDtoResponseEntity().getBody());
		DtoValidator.to().validate(dataTable.getFirst(),
			this.getWorld().getAccountTransactionDtoResponseEntity().getBody());
	}

	@And("the response account transaction list has the following account contents:")
	public void theResponseAccountTransactionListHasTheFollowingAccountContents(
		final List<Map<String, String>> dataTable) {

		assertNotNull(this.getWorld().getAccountTransactionListDtoResponseEntity().getBody());
		DtoValidator.to().validate(dataTable.getFirst(),
			this.getWorld().getAccountTransactionListDtoResponseEntity().getBody());
	}

	@And("the response account transaction list has the following transaction contents:")
	public void theResponseAccountTransactionListHasTheFollowingTransactionContents(
		final List<Map<String, String>> dataTable) {

		assertNotNull(this.getWorld().getAccountTransactionListDtoResponseEntity().getBody());
		assertNotNull(this.getWorld().getAccountTransactionListDtoResponseEntity().getBody().getTransactions());
		assertEquals(this.getWorld().getAccountTransactionListDtoResponseEntity().getBody()
			.getTransactions().size(), dataTable.size());

		IntStream.range(0, dataTable.size()).forEach(i ->
			DtoValidator.to().validate(dataTable.get(i),
				this.getWorld().getAccountTransactionListDtoResponseEntity().getBody().getTransactions().get(i))
		);
	}

	@And("the response contains the following error:")
	public void theResponseContainsTheFollowingError(List<Map<String, String>> dataTable) {

		final BankErrorResponse error = this.retrieveStandardError(this.getWorld().getValidationExceptions());
		Assertions.assertDoesNotThrow(
			() -> DtoValidator.to().validate(dataTable.getFirst(), error.getErrors().getFirst())
		);
	}

	private void saveDefaultUsers() {

		this.userRepository.saveAll(
			List.of(
				UserEntity.builder()
					.withId("12345678A")
					.withDni("12345678A")
					.withUsername("jdoe")
					.withPassword("hashedPassword123")
					.withEmail("jdoe@example.com")
					.withPhone("+34 600123456")
					.withAddress("Mayor Street 10, Madrid")
					.withCountry("Spain")
					.build(),
				UserEntity.builder()
					.withId("87654321B")
					.withDni("87654321B")
					.withUsername("asmith")
					.withPassword("hashedPassword456")
					.withEmail("asmith@example.com")
					.withPhone("+34 611987654")
					.withAddress("Gran Vía Avenue 25, Barcelona")
					.withCountry("España")
					.build()
			)
		);
	}

	private void saveDefaultAccounts() {

		this.accountRepository.saveAll(
			List.of(
				AccountEntity.builder()
					.withId("ES9121000418450200051332")
					.withIban("ES9121000418450200051332")
					.withDni("12345678A")
					.withUsername("jdoe")
					.withHolderName("John Doe")
					.withBalance(BigDecimal.valueOf(1500.75))
					.withCurrency("EUR")
					.build(),
				AccountEntity.builder()
					.withId("ES7620770024003102575766")
					.withIban("ES7620770024003102575766")
					.withDni("87654321B")
					.withUsername("asmith")
					.withHolderName("Alice Smith")
					.withBalance(BigDecimal.valueOf(250.00))
					.withCurrency("EUR")
					.build()
			)
		);
	}

	private void saveDefaultTransactions() {

		this.transactionRepository.saveAll(
			List.of(
				TransactionEntity.builder()
					.withId("6931afb3d92da155bc9dc29d")
					.withTransactionCode("TRF-20251204-0001")
					.withIbanSource("ES9121000418450200051332")
					.withAmount(BigDecimal.valueOf(250.75))
					.withCurrency("EUR")
					.withTransactionDate(Instant.parse("2025-12-04T15:37:00Z"))
					.withDescription("Monthly payroll payment")
					.withTransactionType(TransactionType.TRANSFER)
					.withIbanDestination("ES7620770024003102575766")
					.build(),
				TransactionEntity.builder()
					.withId("6932dfb8aeaf387d36dd6581")
					.withTransactionCode("DEP-20251204-0002")
					.withIbanSource("ES9121000418450200051332")
					.withAmount(BigDecimal.valueOf(1000.00))
					.withCurrency("EUR")
					.withTransactionDate(Instant.parse("2025-12-04T15:40:00Z"))
					.withDescription("Initial deposit into account")
					.withTransactionType(TransactionType.DEPOSIT)
					.build()
			)
		);
	}
}
