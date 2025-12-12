package com.project.bank.support.client;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

public class DataTableFieldSetup {

	public static void of(final Map<String, String> row, String fieldName, Consumer<String> setter,
						  String defaultValue) {

		addFieldToBuilder(row, fieldName, setter,
			defaultValue);
	}

	public static void ofBigDecimal(final Map<String, String> row, String fieldName, Consumer<BigDecimal> setter) {

		if (Objects.nonNull(row.get(fieldName))) {
			final BigDecimal value = replaceTagsBigDecimal(row.get(fieldName));
			setter.accept(value);
		}
	}

	public static void ofInstant(final Map<String, String> row, String fieldName, Consumer<Instant> setter) {

		if (Objects.nonNull(row.get(fieldName))) {
			final Instant value = replaceTagsInstant(row.get(fieldName));
			setter.accept(value);
		}
	}

	public static void of(final Map<String, String> row, String fieldName, Consumer<String> setter) {

		addFieldToBuilder(row, fieldName, setter,
			null);
	}

	private static void addFieldToBuilder(final Map<String, String> row, String fieldName, Consumer<String> setter,
										  String defaultValue) {

		final String value = replaceTags(row.getOrDefault(fieldName, defaultValue));

		setter.accept(value);
	}

	public static String replaceTags(final String fieldValue) {

		if (Objects.isNull(fieldValue)) {
			return null;
		}

		return switch (fieldValue.toLowerCase()) {
			case "<null>" -> null;
			case "<now>" -> Instant.now().toString();
			default -> fieldValue;
		};
	}

	public static BigDecimal replaceTagsBigDecimal(final String fieldValue) {

		if (Objects.isNull(fieldValue)) {
			return null;
		}

		return switch (fieldValue.toLowerCase()) {
			case "<null>" -> null;
			default -> new BigDecimal(fieldValue);
		};
	}

	public static Instant replaceTagsInstant(final String fieldValue) {

		if (Objects.isNull(fieldValue)) {
			return null;
		}

		return switch (fieldValue.toLowerCase()) {
			case "<null>" -> null;
			case "<now>" -> Instant.now();
			default -> Instant.parse(fieldValue);
		};
	}
}
