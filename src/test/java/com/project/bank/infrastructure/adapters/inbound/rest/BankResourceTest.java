package com.project.bank.infrastructure.adapters.inbound.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.bank.application.ApplicationMother;
import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.infrastructure.adapters.InfrastructureMother;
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
@WebMvcTest(BankResourceTest.class)
class BankResourceTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@MockitoBean
	private CreateUserAccountUseCase createUserAccountUseCase;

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
			.andExpect(jsonPath("$.dni").value(expectedUserAccountDto.getDni()));

		ArgumentCaptor<CreateUserAccountUseCaseInput> inputCaptor = ArgumentCaptor.forClass(
			CreateUserAccountUseCaseInput.class);

		verify(createUserAccountUseCase).execute(inputCaptor.capture());
		CreateUserAccountUseCaseInput sut = inputCaptor.getValue();

		// Then
		assertNotNull(sut);
		assertEquals(expectedUserAccountDto.getDni(), sut.dni());
//		assertEquals(expectedUserAccountDto.getUsername(), sut.getUsername());
//		assertEquals(expectedUserAccountDto.getPassword(), sut.getPassword());
//		assertEquals(expectedUserAccountDto.getEmail(), sut.getEmail());
//		assertEquals(expectedUserAccountDto.getPhone(), sut.getPhone());
//		assertEquals(expectedUserAccountDto.getAddress(), sut.getAddress());
//		assertEquals(expectedUserAccountDto.getCountry(), sut.getCountry());
//		assertEquals(expectedUserAccountDto.getIban(), sut.getIban());
//		assertEquals(expectedUserAccountDto.getHolderName(), sut.getHolderName());
//		assertEquals(expectedUserAccountDto.getBalance(), sut.getBalance());
//		assertEquals(expectedUserAccountDto.getCurrency(), sut.getCurrency());
	}
}
