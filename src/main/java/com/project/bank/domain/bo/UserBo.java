package com.project.bank.domain.bo;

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
				.withName("VR001")
				.withPrecondition(user -> Objects.nonNull(user.getDni()))
				.withAction(user -> {
					if (!user.getDni().matches("\\d{8}[A-Z]$")) {
						return Optional.of(
							new RuntimeException("Dni incorrect format. Must have 8 digits and one letter.")
						);
					}
					return Optional.empty();
				})
				.build()
		);
	}
}
