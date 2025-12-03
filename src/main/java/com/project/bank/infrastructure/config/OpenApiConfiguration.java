package com.project.bank.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

	@Bean
	public OpenAPI customOpenAPI() {

		return new OpenAPI()
			.components(new Components())
			.info(new Info()
				.title("Bank API")
				.version("1.0.0")
				.description("Bank API. Project designed to use Spring Boot with connection to a MongoDB database"));
	}
}
