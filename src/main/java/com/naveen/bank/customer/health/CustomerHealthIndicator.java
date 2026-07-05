package com.naveen.bank.customer.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class CustomerHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {

        return Health.up()
                .withDetail("Application", "Customer Service")
                .withDetail("Status", "Running")
                .withDetail("Version", "1.0.0")
                .withDetail("Environment", "Local")
                .build();
    }

}