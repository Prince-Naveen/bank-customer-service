package com.naveen.bank.customer.dto.request;

import com.naveen.bank.customer.enums.CustomerType;
import com.naveen.bank.customer.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCustomerRequest {

    @NotBlank(message = "First Name is required")
    private String firstName;

    @NotBlank(message = "Last Name is required")
    private String lastName;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Date of Birth is required")
    private LocalDate dateOfBirth;

    @Email(message = "Invalid Email")
    @NotBlank(message = "Email is required")
    private String email;

    @Pattern(regexp = "^[6-9]\\d{9}$",
            message = "Invalid Mobile Number")
    private String mobile;

    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$",
            message = "Invalid PAN Number")
    private String panNumber;

    @Pattern(regexp = "^\\d{12}$",
            message = "Invalid Aadhaar Number")
    private String aadhaarNumber;

    @NotNull(message = "Customer Type is required")
    private CustomerType customerType;

}