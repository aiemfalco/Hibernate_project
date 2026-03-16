package com.finconsgroup.academy.fgbrewery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class Brewery {

	public static void main(String[] args) {
		SpringApplication.run(Brewery.class, args);
	}

}
