package com.project.bank.infrastructure.adapters.outbound.persistence.entities;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(setterPrefix = "with")
@Document(collection = "accounts")
public class AccountEntity {

	@Id
	private String id;
	private String iban;
	private String dni;
	private String username;
	private String holderName;
	private BigDecimal balance;
	private String currency;
}
