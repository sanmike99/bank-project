package com.project.bank.infrastructure.adapters.inbound.rest;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.bank.application.ApplicationMother;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.CreateAccountTransactionUseCase.CreateAccountTransactionUseCaseOutput;
import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseInput;
import com.project.bank.application.usecases.GetAccountTransactionUseCase.GetAccountTransactionUseCaseOutput;
import com.project.bank.infrastructure.adapters.InfrastructureMother;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionListDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

@ExtendWith(SpringExtension.class)
@WebMvcTest(BankResource.class)
class BankResourceTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@MockitoBean
	private CreateUserAccountUseCase createUserAccountUseCase;

	@MockitoBean
	private CreateAccountTransactionUseCase createAccountTransactionUseCase;

	@MockitoBean
	private GetAccountTransactionUseCase getAccountTransactionUseCase;

	@Test
	void whenCreateUserAccountGivenValidDtoInputShouldReturnCreatedAndUserAccountDto() throws Exception {
		// Given
		UserAccountDto expectedUserAccountDto = InfrastructureMother.construct().userAccountDtoBuilder().build();
		CreateUserAccountUseCaseOutput createUserAccountUseCaseOutput = ApplicationMother.construct()
			.createUserAccountUseCaseOutputBuilder().build();

		// When
		when(createUserAccountUseCase.execute(any(CreateUserAccountUseCaseInput.class)))
			.thenReturn(CompletableFuture.completedFuture(createUserAccountUseCaseOutput));

		mockMvc.perform(
				post("/v1/bank/accounts")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.content(objectMapper.writeValueAsString(expectedUserAccountDto)))
			.andExpect(status().isCreated())
			.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$.dni").value(expectedUserAccountDto.getDni()))
			.andExpect(jsonPath("$.username").value(expectedUserAccountDto.getUsername()))
			.andExpect(jsonPath("$.password").value(expectedUserAccountDto.getPassword()))
			.andExpect(jsonPath("$.email").value(expectedUserAccountDto.getEmail()))
			.andExpect(jsonPath("$.phone").value(expectedUserAccountDto.getPhone()))
			.andExpect(jsonPath("$.address").value(expectedUserAccountDto.getAddress()))
			.andExpect(jsonPath("$.country").value(expectedUserAccountDto.getCountry()))
			.andExpect(jsonPath("$.iban").value(expectedUserAccountDto.getIban()))
			.andExpect(jsonPath("$.holderName").value(expectedUserAccountDto.getHolderName()))
			.andExpect(jsonPath("$.balance").value(expectedUserAccountDto.getBalance()))
			.andExpect(jsonPath("$.currency").value(expectedUserAccountDto.getCurrency()));

		ArgumentCaptor<CreateUserAccountUseCaseInput> inputCaptor = ArgumentCaptor.forClass(
			CreateUserAccountUseCaseInput.class);

		verify(createUserAccountUseCase).execute(inputCaptor.capture());
		CreateUserAccountUseCaseInput sut = inputCaptor.getValue();

		// Then
		assertNotNull(sut);
		assertEquals(expectedUserAccountDto.getDni(), sut.dni());
		assertEquals(expectedUserAccountDto.getUsername(), sut.username());
		assertEquals(expectedUserAccountDto.getPassword(), sut.password());
		assertEquals(expectedUserAccountDto.getEmail(), sut.email());
		assertEquals(expectedUserAccountDto.getPhone(), sut.phone());
		assertEquals(expectedUserAccountDto.getAddress(), sut.address());
		assertEquals(expectedUserAccountDto.getCountry(), sut.country());
		assertEquals(expectedUserAccountDto.getIban(), sut.iban());
		assertEquals(expectedUserAccountDto.getHolderName(), sut.holderName());
		assertEquals(expectedUserAccountDto.getBalance(), sut.balance());
		assertEquals(expectedUserAccountDto.getCurrency(), sut.currency());
	}

	@Test
	void whenCreateAccountTransactionGivenValidDtoInputShouldReturnCreatedAndAccountTransactionDto() throws Exception {
		// Given
		AccountTransactionDto expectedAccountTransactionDto =
			InfrastructureMother.construct().accountTransactionDtoBuilder().build();
		CreateAccountTransactionUseCaseOutput createAccountTransactionUseCaseOutput = ApplicationMother.construct()
			.createAccountTransactionUseCaseOutputBuilder().build();

		// When
		when(createAccountTransactionUseCase.execute(any(CreateAccountTransactionUseCaseInput.class)))
			.thenReturn(CompletableFuture.completedFuture(createAccountTransactionUseCaseOutput));

		mockMvc.perform(
				post("/v1/bank/transactions")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.content(objectMapper.writeValueAsString(expectedAccountTransactionDto)))
			.andExpect(status().isCreated())
			.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$.transactionCode").value(expectedAccountTransactionDto.getTransactionCode()))
			.andExpect(jsonPath("$.ibanSource").value(expectedAccountTransactionDto.getIbanSource()))
			.andExpect(jsonPath("$.amount").value(expectedAccountTransactionDto.getAmount()))
			.andExpect(jsonPath("$.currency").value(expectedAccountTransactionDto.getCurrency()))
			.andExpect(
				jsonPath("$.transactionDate").value(expectedAccountTransactionDto.getTransactionDate().toString()))
			.andExpect(jsonPath("$.description").value(expectedAccountTransactionDto.getDescription()))
			.andExpect(
				jsonPath("$.transactionType").value(expectedAccountTransactionDto.getTransactionType().toString()))
			.andExpect(jsonPath("$.ibanDestination").value(expectedAccountTransactionDto.getIbanDestination()));

		ArgumentCaptor<CreateAccountTransactionUseCaseInput> inputCaptor = ArgumentCaptor.forClass(
			CreateAccountTransactionUseCaseInput.class);

		verify(createAccountTransactionUseCase).execute(inputCaptor.capture());
		CreateAccountTransactionUseCaseInput sut = inputCaptor.getValue();

		// Then
		assertNotNull(sut);
		assertEquals(expectedAccountTransactionDto.getTransactionCode(), sut.transactionCode());
		assertEquals(expectedAccountTransactionDto.getIbanSource(), sut.ibanSource());
		assertEquals(expectedAccountTransactionDto.getAmount(), sut.amount());
		assertEquals(expectedAccountTransactionDto.getCurrency(), sut.currency());
		assertEquals(expectedAccountTransactionDto.getTransactionDate(), sut.transactionDate());
		assertEquals(expectedAccountTransactionDto.getDescription(), sut.description());
		assertEquals(expectedAccountTransactionDto.getTransactionType(), sut.transactionType());
		assertEquals(expectedAccountTransactionDto.getIbanDestination(), sut.ibanDestination());
	}

	@Test
	void whenGetAccountTransactionListGivenValidIbanInputShouldReturnAccountTransactionListDto() throws Exception {
		// Given
		AccountTransactionListDto expectedAccountTransactionListDto =
			InfrastructureMother.construct().accountTransactionListDtoBuilder().build();
		GetAccountTransactionUseCaseOutput getAccountTransactionUseCaseOutput = ApplicationMother.construct()
			.getAccountTransactionUseCaseOutputBuilder().build();

		// When
		when(getAccountTransactionUseCase.execute(any(GetAccountTransactionUseCaseInput.class)))
			.thenReturn(CompletableFuture.completedFuture(getAccountTransactionUseCaseOutput));

		mockMvc.perform(
				get("/v1/bank/accounts/ES9121000418450200051332"))
			.andExpect(status().isOk())
			.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$.iban").value(expectedAccountTransactionListDto.getIban()))
			.andExpect(jsonPath("$.userName").value(expectedAccountTransactionListDto.getUserName()))
			.andExpect(jsonPath("$.balance").value(expectedAccountTransactionListDto.getBalance()))
			.andExpect(jsonPath("$.transactions", hasSize(1)))
			.andExpect(jsonPath("$.transactions[0].ibanSource").value(
				expectedAccountTransactionListDto.getTransactions().getFirst().getIbanSource()))
			.andExpect(jsonPath("$.transactions[0].amount").value(
				expectedAccountTransactionListDto.getTransactions().getFirst().getAmount()))
			.andExpect(jsonPath("$.transactions[0].currency").value(
				expectedAccountTransactionListDto.getTransactions().getFirst().getCurrency()))
			.andExpect(
				jsonPath("$.transactions[0].transactionDate").value(
					expectedAccountTransactionListDto.getTransactions().getFirst().getTransactionDate().toString()))
			.andExpect(jsonPath("$.transactions[0].description").value(
				expectedAccountTransactionListDto.getTransactions().getFirst().getDescription()))
			.andExpect(
				jsonPath("$.transactions[0].transactionType").value(
					expectedAccountTransactionListDto.getTransactions().getFirst().getTransactionType().toString()))
			.andExpect(jsonPath("$.transactions[0].ibanDestination").value(
				expectedAccountTransactionListDto.getTransactions().getFirst().getIbanDestination()));

		ArgumentCaptor<GetAccountTransactionUseCaseInput> inputCaptor = ArgumentCaptor.forClass(
			GetAccountTransactionUseCaseInput.class);

		verify(getAccountTransactionUseCase).execute(inputCaptor.capture());
		GetAccountTransactionUseCaseInput sut = inputCaptor.getValue();

		// Then
		assertNotNull(sut);
		assertEquals(expectedAccountTransactionListDto.getIban(), sut.iban());
	}
}
