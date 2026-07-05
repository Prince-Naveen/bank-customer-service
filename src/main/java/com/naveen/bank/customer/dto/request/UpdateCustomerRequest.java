package com.naveen.bank.customer.dto.request;

import com.naveen.bank.customer.enums.CustomerType;
import com.naveen.bank.customer.enums.CustomerStatus;
import com.naveen.bank.customer.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCustomerRequest {

    private String firstName;

    private String lastName;

    private Gender gender;

    private LocalDate dateOfBirth;

    @Email(message = "Invalid Email")
    private String email;

    @Pattern(regexp = "^[6-9]\\d{9}$",
            message = "Invalid Mobile Number")
    private String mobile;

    private CustomerType customerType;

    private CustomerStatus customerStatus;

    private Boolean kycVerified;

}