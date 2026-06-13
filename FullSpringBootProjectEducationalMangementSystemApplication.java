package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class FullSpringBootProjectEducationalMangementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(FullSpringBootProjectEducationalMangementSystemApplication.class, args);
		System.out.println("Application Started");
	}

}
