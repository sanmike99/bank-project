package com.project.bank.domain.bo;

import com.project.bank.domain.DomainConstants;
import com.project.bank.domain.exceptions.DomainExceptionsCatalog;
import com.project.bank.domain.model.TransactionType;
import com.project.bank.domain.rules.Rule;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(setterPrefix = "with")
public class TransactionBo extends ValidateBo<TransactionBo> {

	private String transactionCode;
	private String ibanSource;
	private BigDecimal amount;
	private String currency;
	private Instant transactionDate;
	private String description;
	private TransactionType transactionType;
	private String ibanDestination;

	@Override
	public List<Rule<TransactionBo>> generateValidationRules() {

		return List.of(
			Rule.<TransactionBo>builder()
				.withName("T-VR001")
				.withPrecondition(transaction -> Objects.nonNull(transaction.getIbanSource()))
				.withAction(transaction -> {
					if (!transaction.getIbanSource().matches(DomainConstants.IBAN_FIELD_PATTERN)) {
						return Optional.of(
							DomainExceptionsCatalog.IBAN_FIELD_EXCEPTION.doThrow(DomainConstants.IBAN_SOURCE_FIELD_NAME)
						);
					}
					return Optional.empty();
				})
				.build(),
			Rule.<TransactionBo>builder()
				.withName("T-VR002")
				.withPrecondition(transaction -> Objects.nonNull(transaction.getTransactionType()))
				.withAction(transaction -> {
					if (this.transactionIbanDestinationRestriction(transaction)) {
						return Optional.of(
							DomainExceptionsCatalog.IBAN_DESTINATION_MANDATORY_FIELD_EXCEPTION.doThrow()
						);
					}
					return Optional.empty();
				})
				.build(),
			Rule.<TransactionBo>builder()
				.withName("T-VR003")
				.withPrecondition(transaction -> Objects.nonNull(transaction.getIbanDestination()))
				.withAction(transaction -> {
					if (!transaction.getIbanDestination().matches(DomainConstants.IBAN_FIELD_PATTERN)) {
						return Optional.of(
							DomainExceptionsCatalog.IBAN_FIELD_EXCEPTION.doThrow(
								DomainConstants.IBAN_DESTINATION_FIELD_NAME)
						);
					}
					return Optional.empty();
				})
				.build(),
			Rule.<TransactionBo>builder()
				.withName("T-VR004")
				.withPrecondition(transaction -> Objects.nonNull(transaction.getAmount()))
				.withAction(transaction -> {
					if (transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
						return Optional.of(
							DomainExceptionsCatalog.AMOUNT_FIELD_EXCEPTION.doThrow()
						);
					}
					return Optional.empty();
				})
				.build()
		);
	}

	private boolean transactionIbanDestinationRestriction(TransactionBo transactionBo) {

		return (transactionBo.getTransactionType().equals(TransactionType.TRANSFER)
			|| transactionBo.getTransactionType().equals(TransactionType.PAYMENT)
		) && Objects.isNull(transactionBo.getIbanDestination());
	}
}
