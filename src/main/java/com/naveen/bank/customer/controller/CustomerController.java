package com.naveen.bank.customer.controller;

import com.naveen.bank.customer.constants.CustomerConstants;
import com.naveen.bank.customer.dto.request.CreateCustomerRequest;
import com.naveen.bank.customer.dto.request.UpdateCustomerRequest;
import com.naveen.bank.customer.dto.response.CustomerResponse;
import com.naveen.bank.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(CustomerConstants.CUSTOMER_BASE_URL)
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    /**
     * Create Customer
     */
    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(
            @Valid @RequestBody CreateCustomerRequest request) {

        return ResponseEntity.ok(
                customerService.createCustomer(request));
    }

    /**
     * Get Customer By UUID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                customerService.getCustomerById(id));
    }

    /**
     * Get Customer By Customer ID
     */
    @GetMapping("/customer-id/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomerByCustomerId(
            @PathVariable String customerId) {

        return ResponseEntity.ok(
                customerService.getCustomerByCustomerId(customerId));
    }

    /**
     * Get Customer By Email
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<CustomerResponse> getCustomerByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                customerService.getCustomerByEmail(email));
    }

    /**
     * Get Customer By Mobile
     */
    @GetMapping("/mobile/{mobile}")
    public ResponseEntity<CustomerResponse> getCustomerByMobile(
            @PathVariable String mobile) {

        return ResponseEntity.ok(
                customerService.getCustomerByMobile(mobile));
    }

    /**
     * Get All Customers
     */
    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAllCustomers() {

        return ResponseEntity.ok(
                customerService.getAllCustomers());
    }

    /**
     * Update Customer
     */
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateCustomerRequest request) {

        return ResponseEntity.ok(
                customerService.updateCustomer(id, request));
    }

    /**
     * Delete Customer
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(
            @PathVariable UUID id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok("Customer Deleted Successfully");
    }

}