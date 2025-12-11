package com.project.bank.infrastructure.adapters.inbound.validators;

import com.project.bank.domain.DomainConstants;
import com.project.bank.domain.rules.Rule;
import com.project.bank.infrastructure.adapters.inbound.dto.AccountTransactionDto;
import com.project.bank.infrastructure.adapters.inbound.dto.UserAccountDto;
import com.project.bank.infrastructure.exceptions.InfrastructureExceptionsCatalog;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class MandatoryValidationRules {

	private MandatoryValidationRules() {}

	public static final String DNI_USER_ACCOUNT_NOT_NULL_RULE = "VR001";
	public static final String IBAN_USER_ACCOUNT_NOT_NULL_RULE = "VR002";
	public static final String BALANCE_USER_ACCOUNT_NOT_NULL_RULE = "VR003";
	public static final String TRANSACTION_CODE_ACCOUNT_TRANSACTION_NOT_NULL_RULE = "VR004";
	public static final String IBAN_SOURCE_ACCOUNT_TRANSACTION_NOT_NULL_RULE = "VR005";
	public static final String AMOUNT_ACCOUNT_TRANSACTION_NOT_NULL_RULE = "VR006";
	public static final String TRANSACTION_DATE_ACCOUNT_TRANSACTION_NOT_NULL_RULE = "VR007";
	public static final String TRANSACTION_TYPE_ACCOUNT_TRANSACTION_NOT_NULL_RULE = "VR008";

	public static List<Rule<UserAccountDto>> getUserAccountDtoMandatoryRules() {

		return List.of(
			Rule.<UserAccountDto>builder()
				.withName(DNI_USER_ACCOUNT_NOT_NULL_RULE)
				.withAction(user ->
					{
						if (Objects.isNull(user.getDni())) {
							return Optional.of(
								InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.doThrow(
									DomainConstants.DNI_FIELD_NAME
								)
							);
						}
						return Optional.empty();
					}
				)
				.build(),
			Rule.<UserAccountDto>builder()
				.withName(IBAN_USER_ACCOUNT_NOT_NULL_RULE)
				.withAction(user ->
					{
						if (Objects.isNull(user.getIban())) {
							return Optional.of(
								InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.doThrow(
									DomainConstants.IBAN_FIELD_NAME
								)
							);
						}
						return Optional.empty();
					}
				)
				.build(),
			Rule.<UserAccountDto>builder()
				.withName(BALANCE_USER_ACCOUNT_NOT_NULL_RULE)
				.withAction(user ->
					{
						if (Objects.isNull(user.getBalance())) {
							return Optional.of(
								InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.doThrow(
									DomainConstants.BALANCE_FIELD_NAME
								)
							);
						}
						return Optional.empty();
					}
				)
				.build()
		);
	}

	public static List<Rule<AccountTransactionDto>> getAccountTransactionDtoMandatoryRules() {

		return List.of(
			Rule.<AccountTransactionDto>builder()
				.withName(TRANSACTION_CODE_ACCOUNT_TRANSACTION_NOT_NULL_RULE)
				.withAction(transaction ->
					{
						if (Objects.isNull(transaction.getTransactionCode())) {
							return Optional.of(
								InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.doThrow(
									DomainConstants.TRANSACTION_CODE_FIELD_NAME
								)
							);
						}
						return Optional.empty();
					}
				)
				.build(),
			Rule.<AccountTransactionDto>builder()
				.withName(IBAN_SOURCE_ACCOUNT_TRANSACTION_NOT_NULL_RULE)
				.withAction(transaction ->
					{
						if (Objects.isNull(transaction.getIbanSource())) {
							return Optional.of(
								InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.doThrow(
									DomainConstants.IBAN_SOURCE_FIELD_NAME
								)
							);
						}
						return Optional.empty();
					}
				)
				.build(),
			Rule.<AccountTransactionDto>builder()
				.withName(AMOUNT_ACCOUNT_TRANSACTION_NOT_NULL_RULE)
				.withAction(transaction ->
					{
						if (Objects.isNull(transaction.getAmount())) {
							return Optional.of(
								InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.doThrow(
									DomainConstants.AMOUNT_FIELD_NAME
								)
							);
						}
						return Optional.empty();
					}
				)
				.build(),
			Rule.<AccountTransactionDto>builder()
				.withName(TRANSACTION_DATE_ACCOUNT_TRANSACTION_NOT_NULL_RULE)
				.withAction(transaction ->
					{
						if (Objects.isNull(transaction.getTransactionDate())) {
							return Optional.of(
								InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.doThrow(
									DomainConstants.TRANSACTION_DATE_FIELD_NAME
								)
							);
						}
						return Optional.empty();
					}
				)
				.build(),
			Rule.<AccountTransactionDto>builder()
				.withName(TRANSACTION_TYPE_ACCOUNT_TRANSACTION_NOT_NULL_RULE)
				.withAction(transaction ->
					{
						if (Objects.isNull(transaction.getTransactionType())) {
							return Optional.of(
								InfrastructureExceptionsCatalog.MISSING_MANDATORY_FIELD.doThrow(
									DomainConstants.TRANSACTION_TYPE_FIELD_NAME
								)
							);
						}
						return Optional.empty();
					}
				)
				.build()
		);
	}
}
