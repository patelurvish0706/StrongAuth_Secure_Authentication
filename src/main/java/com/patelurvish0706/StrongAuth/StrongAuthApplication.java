package com.patelurvish0706.StrongAuth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class StrongAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(StrongAuthApplication.class, args);
		System.out.println("\nRunning Correctly...");
	}

}
