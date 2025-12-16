package com.project.bank.infrastructure.config;

import com.project.bank.domain.DomainConstants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Value("${app.security.admin-user}") private String adminUser;
	@Value("${app.security.admin-pass}") private String adminPass;
	@Value("${app.security.client-user}") private String clientUser;
	@Value("${app.security.client-pass}") private String clientPass;

	@Bean
	PasswordEncoder passwordEncoder() {

		return new BCryptPasswordEncoder();
	}

	@Bean
	UserDetailsService userDetailsService(PasswordEncoder encoder) {

		UserDetails admin = User.withUsername(adminUser)
			.password(encoder.encode(adminPass))
			.roles("ADMIN")
			.build();

		UserDetails client = User.withUsername(clientUser)
			.password(encoder.encode(clientPass))
			.roles("CLIENT")
			.build();

		return new InMemoryUserDetailsManager(admin, client);
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		return http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(
				authorizeRequests -> authorizeRequests
					.requestMatchers(
						"/actuator/health", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
					.requestMatchers(
						HttpMethod.POST, "/v1/bank/accounts").hasRole(DomainConstants.ADMIN_SECURITY_FIELD_NAME)
					.requestMatchers(HttpMethod.POST, "/v1/bank/transactions").hasAnyRole(
						DomainConstants.ADMIN_SECURITY_FIELD_NAME, DomainConstants.USER_SECURITY_FIELD_NAME)
					.requestMatchers(HttpMethod.GET, "/v1/bank/accounts/**").hasAnyRole(
						DomainConstants.ADMIN_SECURITY_FIELD_NAME, DomainConstants.USER_SECURITY_FIELD_NAME)
					.anyRequest().authenticated()
			)
			.httpBasic(Customizer.withDefaults())
			.build();
	}
}
