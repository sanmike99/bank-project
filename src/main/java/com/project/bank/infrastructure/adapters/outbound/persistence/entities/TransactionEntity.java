package com.project.bank.infrastructure.adapters.outbound.persistence.entities;

import com.project.bank.domain.model.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;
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
@Document(collection = "transactions")
public class TransactionEntity {

	@Id
	private String id;
	private String transactionCode;
	private String ibanSource;
	private BigDecimal amount;
	private String currency;
	private Instant transactionDate;
	private String description;
	private TransactionType transactionType;
	private String ibanDestination;
}
