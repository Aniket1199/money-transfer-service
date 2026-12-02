package com.example.moneytransfer;

import java.time.Clock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EntityScan
//@EnableJpaRepositories
@ConfigurationPropertiesScan

public class MoneyTransferServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MoneyTransferServiceApplication.class, args);
	}
		@Bean 
		Clock clock(){ 
			return Clock.systemUTC();
			
	}
}

