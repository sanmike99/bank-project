package com.project.bank.infrastructure.adapters.inbound.validators;

import com.project.bank.domain.rules.Rule;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class MandatoryValidationRules {

	private MandatoryValidationRules() {}

	public static final String USER_ACCOUNT_DNI_NOT_NULL_RULE = "VR001";
	public static final String USER_ACCOUNT_BALANCE_NOT_NULL_RULE = "VR002";

	public static List<Rule<UserAccountDto>> getUserAccountDtoMandatoryRules() {

		return List.of(
			Rule.<UserAccountDto>builder()
				.withName(USER_ACCOUNT_DNI_NOT_NULL_RULE)
				.withAction(user ->
					{
						if (Objects.isNull(user.getDni())) {
							return Optional.of(new RuntimeException(USER_ACCOUNT_DNI_NOT_NULL_RULE));
						}
						return Optional.empty();
					}
				)
				.build(),
			Rule.<UserAccountDto>builder()
				.withName(USER_ACCOUNT_BALANCE_NOT_NULL_RULE)
				.withAction(user ->
					{
						if (Objects.isNull(user.getBalance())) {
							return Optional.of(new RuntimeException(USER_ACCOUNT_BALANCE_NOT_NULL_RULE));
						}
						return Optional.empty();
					}
				)
				.build()
		);
	}
}
