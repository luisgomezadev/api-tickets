package com.lgdev.tickets;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class TicketsApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(TicketsApiApplication.class, args);
	}

}
