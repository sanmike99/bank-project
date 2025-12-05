package com.project.bank.domain.exceptions;

import java.util.ArrayList;
import java.util.List;
import lombok.Builder;
import lombok.Getter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

@Getter
@Builder(setterPrefix = "with")
public class ValidationExceptions {

	@Builder.Default
	private List<BankException> exceptions = new ArrayList<>();

	public String toExceptionLog() {

		return this.getClass().getSimpleName() + new ToStringBuilder(this, ToStringStyle.JSON_STYLE)
			.append("exceptions", this.exceptions.stream().map(BankException::toString).toList())
			.toString();
	}
}

