package com.project.bank.infrastructure.adapters.inbound.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.project.bank.application.ApplicationMother;
import com.project.bank.application.usecases.CreateUserAccountUseCase;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseInput;
import com.project.bank.application.usecases.CreateUserAccountUseCase.CreateUserAccountUseCaseOutput;
import com.project.bank.infrastructure.adapters.InfrastructureMother;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BankResourceTest {

	@Mock
	private CreateUserAccountUseCase createUserAccountUseCase;

	@InjectMocks
	private BankResource bankResource;

	@Test
	void whenValidDtoInputShouldCreateUserAccount() {
		// Given
		UserAccountDto expectedUserAccountDto = InfrastructureMother.construct().userAccountDtoBuilder().build();
		CreateUserAccountUseCaseOutput createUserAccountUseCaseOutput = ApplicationMother.construct()
			.createUserAccountUseCaseOutputBuilder().build();

		// When
		when(createUserAccountUseCase.execute(any(CreateUserAccountUseCaseInput.class))).thenReturn(
			CompletableFuture.completedFuture(createUserAccountUseCaseOutput));

		UserAccountDto sut = bankResource.createUserAccount(expectedUserAccountDto);

		// Then
		assertNotNull(sut);
		assertEquals(expectedUserAccountDto.getDni(), sut.getDni());
		assertEquals(expectedUserAccountDto.getUsername(), sut.getUsername());
		assertEquals(expectedUserAccountDto.getPassword(), sut.getPassword());
		assertEquals(expectedUserAccountDto.getEmail(), sut.getEmail());
		assertEquals(expectedUserAccountDto.getPhone(), sut.getPhone());
		assertEquals(expectedUserAccountDto.getAddress(), sut.getAddress());
		assertEquals(expectedUserAccountDto.getCountry(), sut.getCountry());
		assertEquals(expectedUserAccountDto.getIban(), sut.getIban());
		assertEquals(expectedUserAccountDto.getHolderName(), sut.getHolderName());
		assertEquals(expectedUserAccountDto.getBalance(), sut.getBalance());
		assertEquals(expectedUserAccountDto.getCurrency(), sut.getCurrency());
	}
}
