package com.barbershop.trims.app.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.barbershop.trims")
public class TrimsApp {

	public static void main(String[] args) {
		SpringApplication.run(TrimsApp.class, args);
	}

}