package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "org.example.repository")
@EntityScan(basePackages = "org.example.domain")
public class ProductApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ProductApplication.class);
        app.setAdditionalProfiles("product");
        app.run(args);
    }
}