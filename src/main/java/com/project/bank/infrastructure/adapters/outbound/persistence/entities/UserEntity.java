package com.project.bank.infrastructure.adapters.outbound.persistence.entities;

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
@Document(collection = "users")
public class UserEntity {

	@Id
	private String id;
	private String dni;
	private String username;
	private String password;
	private String email;
	private String phone;
	private String address;
	private String country;
}
