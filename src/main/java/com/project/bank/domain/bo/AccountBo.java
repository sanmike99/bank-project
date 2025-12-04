package com.project.bank.domain.bo;

import com.project.bank.domain.rules.Rule;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(setterPrefix = "with")
public class AccountBo extends ValidateBo<AccountBo> {

	private String iban;
	private String dni;
	private String username;
	private String holderName;
	private BigDecimal balance;
	private String currency;

	@Override
	public List<Rule<AccountBo>> generateValidationRules() {

		return List.of(
			Rule.<AccountBo>builder()
				.withName("VR002")
				.withPrecondition(user -> Objects.nonNull(user.getBalance()))
				.withAction(user -> {
					if (user.getBalance().compareTo(BigDecimal.ZERO) < 0) {
						return Optional.of(new RuntimeException("Balance can´t be negative"));
					}
					return Optional.empty();
				})
				.build()
		);
	}
}
