package com.dtx.rest.template.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/test")
public class RestTemplateTestController {
	@Autowired
	public RestTemplate template;
	@Value("${service.uri}")
	public String  serviceUrl ;
	
	@GetMapping("/t1")
	public ResponseEntity<String> getMessage(){
		System.out.println("uri is :"+ serviceUrl);
		String msg = template.getForEntity(serviceUrl,String.class).getBody();
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	public String getName() {
		return "Satya";
	}

}
