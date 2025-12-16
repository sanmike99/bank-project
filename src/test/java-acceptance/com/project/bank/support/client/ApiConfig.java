package com.project.bank.support.client;

import feign.Logger.Level;
import feign.RequestInterceptor;
import feign.okhttp.OkHttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class ApiConfig {

	@Bean
	Level feignLoggerLevel() {

		return Level.FULL;
	}

	@Bean
	public OkHttpClient client() {

		return new OkHttpClient();
	}

	@Value("${app.security.admin-user}") private String adminUser;
	@Value("${app.security.admin-pass}") private String adminPass;
	@Value("${app.security.client-user}") private String clientUser;
	@Value("${app.security.client-pass}") private String clientPass;

	@Bean
	public RequestInterceptor requestInterceptor() {

		return template -> {

			String auth = adminUser + ":" + adminPass;

			String base64Auth = "Basic " + java.util.Base64.getEncoder().encodeToString(auth.getBytes());

			template.header(HttpHeaders.AUTHORIZATION, base64Auth);
		};
	}

	@Bean
	public PasswordEncoder passwordEncoder() {

		return new BCryptPasswordEncoder();
	}

}
