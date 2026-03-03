package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		// Safety flag for running Spring on newer JDKs
		System.setProperty("spring.classformat.ignore", "true");
		SpringApplication.run(DemoApplication.class, args);
	}

}