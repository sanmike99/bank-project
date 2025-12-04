package com.project.bank.infrastructure.adapters.outbound.user;

import com.project.bank.domain.bo.UserBo;
import com.project.bank.domain.serviceports.UserServicePort;
import com.project.bank.infrastructure.adapters.outbound.persistence.PersistenceConverters;
import com.project.bank.infrastructure.adapters.outbound.persistence.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MongoUserServiceAdapter implements UserServicePort {

	private final UserRepository userRepository;

	@Override
	public UserBo createUser(final UserBo newUserBo) {

		return PersistenceConverters.to().userBoFrom(
			this.userRepository.findById(newUserBo.getDni())
				.orElseGet(() -> this.userRepository.save(
					PersistenceConverters.to().userEntityFrom(newUserBo))
				)
		);
	}
}
