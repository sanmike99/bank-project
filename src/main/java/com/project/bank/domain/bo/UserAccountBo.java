package com.project.bank.domain.bo;

import com.project.bank.domain.rules.Rule;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(setterPrefix = "with")
public class UserAccountBo extends ValidateBo<UserAccountBo> {

	private String id;
	private String username;
	private String password;
	private String holderName;
	private String iban;
	private Integer balance;
	private String email;
	private String phone;
	private String address;
	private String country;

	@Override
	public List<Rule<UserAccountBo>> generateValidationRules() {

		return List.of(
			Rule.<UserAccountBo>builder()
				.withName("VR002")
				.withPrecondition(user -> Objects.nonNull(user.getBalance()))
				.withAction(user -> {
					if (user.getBalance() < 0) {
						return Optional.of(new RuntimeException("Balance can´t be negative"));
					}
					return Optional.empty();
				})
				.build()
		);
	}
}
