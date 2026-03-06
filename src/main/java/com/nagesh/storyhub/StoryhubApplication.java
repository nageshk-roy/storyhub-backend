package com.nagesh.storyhub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class StoryhubApplication {

	public static void main(String[] args) {
		SpringApplication.run(StoryhubApplication.class, args);
	}

}
