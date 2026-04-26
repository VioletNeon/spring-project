package org.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "org.payment.repository")
@EntityScan(basePackages = "org.payment.domain")
public class PaymentApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(PaymentApplication.class);
        app.setAdditionalProfiles("payment");
        app.run(args);
    }
}