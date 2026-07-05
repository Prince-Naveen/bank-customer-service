package com.naveen.bank.customer.producer;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDeletedEvent {

    private UUID customerId;

    private String customerNumber;

    private LocalDateTime deletedAt;

}