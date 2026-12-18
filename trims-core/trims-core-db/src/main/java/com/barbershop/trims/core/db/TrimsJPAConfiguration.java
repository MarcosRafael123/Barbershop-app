package com.barbershop.trims.core.db;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan("com.barbershop.trims.core.db.sql.persistence.domain")
@EnableJpaRepositories(basePackages = "com.barbershop.trims.core.db.sql.persistence.repository")
public class TrimsJPAConfiguration {
    
}
