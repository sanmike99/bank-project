package com.project.bank.support.client;

import feign.Logger.Level;
import feign.okhttp.OkHttpClient;
import org.springframework.context.annotation.Bean;

public class ApiConfig {

	@Bean
	Level feignLoggerLevel() {

		return Level.FULL;
	}

	@Bean
	public OkHttpClient client() {

		return new OkHttpClient();
	}
}
