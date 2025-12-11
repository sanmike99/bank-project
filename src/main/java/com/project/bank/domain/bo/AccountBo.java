package com.project.bank.domain.bo;

import com.project.bank.domain.DomainConstants;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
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
				.withName("A-VR001")
				.withPrecondition(account -> Objects.nonNull(account.getIban()))
				.withAction(account -> {
					if (!account.getIban().matches(DomainConstants.IBAN_FIELD_PATTERN)) {
						return Optional.of(
							DomainExceptionsCatalog.IBAN_FIELD_EXCEPTION.doThrow(DomainConstants.IBAN_FIELD_NAME)
						);
					}
					return Optional.empty();
				})
				.build(),
			Rule.<AccountBo>builder()
				.withName("A-VR002")
				.withPrecondition(account -> Objects.nonNull(account.getBalance()))
				.withAction(account -> {
					if (account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
						return Optional.of(
							DomainExceptionsCatalog.BALANCE_FIELD_EXCEPTION.doThrow()
						);
					}
					return Optional.empty();
				})
				.build()
		);
	}
}
