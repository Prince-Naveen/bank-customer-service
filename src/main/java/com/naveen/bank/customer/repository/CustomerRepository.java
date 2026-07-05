package com.naveen.bank.customer.repository;

import com.naveen.bank.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    /**
     * Find Customer
     */
    Optional<Customer> findByCustomerId(String customerId);

    Optional<Customer> findByEmail(String email);

    Optional<Customer> findByMobile(String mobile);

    /**
     * Validation
     */
    boolean existsByCustomerId(String customerId);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

    boolean existsByPanNumber(String panNumber);

    boolean existsByAadhaarNumber(String aadhaarNumber);

}