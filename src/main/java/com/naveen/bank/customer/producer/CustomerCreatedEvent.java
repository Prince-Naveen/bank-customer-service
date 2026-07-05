package com.naveen.bank.customer.producer;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerCreatedEvent {

    private UUID customerId;

    private String customerNumber;

    private String firstName;

    private String lastName;

    private String email;

    private String mobile;

    private LocalDateTime createdAt;

}