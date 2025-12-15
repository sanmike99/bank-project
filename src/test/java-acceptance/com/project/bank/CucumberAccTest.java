package com.project.bank;

import io.cucumber.junit.platform.engine.Constants;
import io.cucumber.spring.CucumberContextConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;

@Slf4j
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ComponentScan(basePackages = {"com.project.bank"})
@ConfigurationParameter(key = Constants.GLUE_PROPERTY_NAME, value = "com.project.bank")
@CucumberContextConfiguration
@ContextConfiguration(name = "steps", classes = {Application.class})
@EnableFeignClients
@SpringBootTest(classes = {Application.class}, webEnvironment = WebEnvironment.DEFINED_PORT)
@ActiveProfiles({"acceptance"})
public class CucumberAccTest {

	@Test
	void startTesting() {

		log.info("Starting Cucumber Test Suite");
	}
}
