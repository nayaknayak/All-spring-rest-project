package com.dtx.rest.template;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class SpringRestProj02RestTemplateApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringRestProj02RestTemplateApplication.class, args);
	}
	@Bean("template")
	public RestTemplate getRestTemplate() {
		return new RestTemplate();
	}
}
