package com.example.secureMe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing //for created_at and updated_at columns
public class SecureMeApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecureMeApplication.class, args);
	}

}
