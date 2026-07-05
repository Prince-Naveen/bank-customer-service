package com.naveen.bank.customer.dto.response;

import com.naveen.bank.customer.enums.CustomerStatus;
import com.naveen.bank.customer.enums.CustomerType;
import com.naveen.bank.customer.enums.Gender;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {

    private UUID id;

    private String customerId;

    private String firstName;

    private String lastName;

    private Gender gender;

    private LocalDate dateOfBirth;

    private String email;

    private String mobile;

    private String panNumber;

    private String aadhaarNumber;

    private CustomerType customerType;

    private CustomerStatus customerStatus;

    private Boolean kycVerified;

}