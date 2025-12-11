package com.project.bank.domain.bo;

import com.project.bank.domain.DomainConstants;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.rules.Rule;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(setterPrefix = "with")
public class UserBo extends ValidateBo<UserBo> {

	private String dni;
	private String username;
	private String password;
	private String email;
	private String phone;
	private String address;
	private String country;

	@Override
	public List<Rule<UserBo>> generateValidationRules() {

		return List.of(
			Rule.<UserBo>builder()
				.withName("U-VR001")
				.withPrecondition(user -> Objects.nonNull(user.getDni()))
				.withAction(user -> {
					if (!user.getDni().matches(DomainConstants.DNI_FIELD_PATTERN)) {
						return Optional.of(
							DomainExceptionsCatalog.DNI_FIELD_EXCEPTION.doThrow()
						);
					}
					return Optional.empty();
				})
				.build()
		);
	}
}
