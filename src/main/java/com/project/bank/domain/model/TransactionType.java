package com.project.bank.domain.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TransactionType {
	DEPOSIT("DEPOSIT"),
	WITHDRAW("WITHDRAW"),
	TRANSFER("TRANSFER"),
	PAYMENT("PAYMENT"),
	REFUND("REFUND"),
	;

	private String value;

	private TransactionType(String value) {

		this.value = value;
	}

	@JsonValue
	public String getValue() {

		return this.value;
	}

	public String toString() {

		return String.valueOf(this.value);
	}

	@JsonCreator
	public static TransactionType fromValue(String value) {

		for (TransactionType b : values()) {
			if (b.value.equals(value)) {
				return b;
			}
		}

		throw new IllegalArgumentException("Unexpected value '" + value + "'");
	}
}
