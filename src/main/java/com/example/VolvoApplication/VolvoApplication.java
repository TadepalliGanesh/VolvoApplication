package com.example.VolvoApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class VolvoApplication {

	public static void main(String[] args) {
		SpringApplication.run(VolvoApplication.class, args);
	}

}
