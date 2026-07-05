package com.naveen.bank.customer.entity;

import com.naveen.bank.customer.enums.CustomerStatus;
import com.naveen.bank.customer.enums.CustomerType;
import com.naveen.bank.customer.enums.Gender;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "customers",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "customer_id"),
                @UniqueConstraint(columnNames = "email"),
                @UniqueConstraint(columnNames = "mobile"),
                @UniqueConstraint(columnNames = "pan_number"),
                @UniqueConstraint(columnNames = "aadhaar_number")
        }
)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class Customer extends BaseEntity {

    @Column(name = "customer_id",
            nullable = false,
            unique = true,
            length = 30)
    private String customerId;

    @Column(name = "first_name",
            nullable = false,
            length = 100)
    private String firstName;

    @Column(name = "last_name",
            nullable = false,
            length = 100)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender",
            nullable = false,
            length = 20)
    private Gender gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "email",
            nullable = false,
            unique = true,
            length = 150)
    private String email;

    @Column(name = "mobile",
            nullable = false,
            unique = true,
            length = 10)
    private String mobile;

    @Column(name = "pan_number",
            nullable = false,
            unique = true,
            length = 10)
    private String panNumber;

    @Column(name = "aadhaar_number",
            nullable = false,
            unique = true,
            length = 12)
    private String aadhaarNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type",
            nullable = false)
    private CustomerType customerType;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_status",
            nullable = false)
    @Builder.Default
    private CustomerStatus customerStatus = CustomerStatus.ACTIVE;

    @Column(name = "kyc_verified",
            nullable = false)
    @Builder.Default
    private Boolean kycVerified = Boolean.FALSE;

}