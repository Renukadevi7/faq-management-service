package com.example.faq_management_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class FaqManagementServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FaqManagementServiceApplication.class, args);
	}

}
