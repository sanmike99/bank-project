package com.project.bank.infrastructure.adapters.outbound.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.project.bank.domain.DomainMother;
import com.project.bank.domain.bo.UserBo;
import com.project.bank.infrastructure.adapters.InfrastructureMother;
import com.project.bank.infrastructure.adapters.outbound.persistence.entities.UserEntity;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.UserRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MongoUserServiceAdapterTest {

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private MongoUserServiceAdapter mongoUserServiceAdapter;

	@Test
	void whenValidUserBoInputAndUserNotExistsInRepositoryShouldReturnCreatedUser() {
		// Given
		UserBo expectedUserBo = DomainMother.construct().userBoBuilder().build();
		UserEntity userEntity = InfrastructureMother.construct().userEntityBuilder().build();

		// When
		when(userRepository.findById(expectedUserBo.getDni())).thenReturn(Optional.empty());
		when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);

		UserBo sut = mongoUserServiceAdapter.createUser(expectedUserBo);

		// Then
		assertNotNull(sut);
		assertEquals(expectedUserBo.getDni(), sut.getDni());
		assertEquals(expectedUserBo.getUsername(), sut.getUsername());
		assertEquals(expectedUserBo.getPassword(), sut.getPassword());
		assertEquals(expectedUserBo.getEmail(), sut.getEmail());
		assertEquals(expectedUserBo.getPhone(), sut.getPhone());
		assertEquals(expectedUserBo.getAddress(), sut.getAddress());
		assertEquals(expectedUserBo.getCountry(), sut.getCountry());

		verify(userRepository, times(1)).findById(expectedUserBo.getDni());
		verify(userRepository, times(1)).save(any(UserEntity.class));
	}

	@Test
	void whenValidUserBoInputAndUserAlreadyExistsInRepositoryShouldReturnGottenUser() {
		// Given
		UserBo newUserBo = DomainMother.construct().userBoBuilder().build();
		UserEntity userEntity = InfrastructureMother.construct().userEntityBuilder().build();

		// When
		when(userRepository.findById(newUserBo.getDni())).thenReturn(Optional.of(userEntity));

		UserBo sut = mongoUserServiceAdapter.createUser(newUserBo);

		// Then
		assertNotNull(sut);
		assertEquals(userEntity.getDni(), sut.getDni());
		assertEquals(userEntity.getUsername(), sut.getUsername());
		assertEquals(userEntity.getPassword(), sut.getPassword());
		assertEquals(userEntity.getEmail(), sut.getEmail());
		assertEquals(userEntity.getPhone(), sut.getPhone());
		assertEquals(userEntity.getAddress(), sut.getAddress());
		assertEquals(userEntity.getCountry(), sut.getCountry());

		verify(userRepository, times(1)).findById(newUserBo.getDni());
		verify(userRepository, never()).save(any(UserEntity.class));
	}
}
