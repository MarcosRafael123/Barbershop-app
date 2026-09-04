package com.barbershop.trims.app.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication(scanBasePackages = "com.barbershop.trims")
@EntityScan("com.barbershop.trims.core.db.sql.persistence.domain")
/*@EnableJpaRepositories(basePackages = "com.silicolife.finance.finflow.core.db.sql.persistence.repository") */
public class TrimsApp {

	public static void main(String[] args) {
		SpringApplication.run(TrimsApp.class, args);
	}

}