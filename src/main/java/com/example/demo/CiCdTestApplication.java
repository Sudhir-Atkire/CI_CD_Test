package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CiCdTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(CiCdTestApplication.class, args);
		
		System.out.println("CI CD Application started...");
	}

}
