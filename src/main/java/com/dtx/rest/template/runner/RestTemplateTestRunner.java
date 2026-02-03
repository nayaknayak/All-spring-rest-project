package com.dtx.rest.template.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
@Component
public class RestTemplateTestRunner implements CommandLineRunner {

	@Autowired
	public RestTemplate template;
	String serviceUrl = "http://localhost:4041/check/all";

	@Override
	public void run(String... args) throws Exception {
		ResponseEntity<String> msg=template.getForEntity(serviceUrl, String.class);
		System.out.println("Message is : "+ msg.getBody());
	}

}
