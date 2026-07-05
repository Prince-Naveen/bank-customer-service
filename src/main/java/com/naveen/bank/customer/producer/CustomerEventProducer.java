package com.naveen.bank.customer.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CustomerEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishCustomerCreated(CustomerCreatedEvent event) {

        kafkaTemplate.send("customer-created", event);

        log.info("Customer Created Event Published : {}",
                event.getCustomerNumber());

    }

    public void publishCustomerUpdated(CustomerUpdatedEvent event) {

        kafkaTemplate.send("customer-updated", event);

        log.info("Customer Updated Event Published : {}",
                event.getCustomerNumber());

    }

    public void publishCustomerDeleted(CustomerDeletedEvent event) {

        kafkaTemplate.send("customer-deleted", event);

        log.info("Customer Deleted Event Published : {}",
                event.getCustomerNumber());

    }

}