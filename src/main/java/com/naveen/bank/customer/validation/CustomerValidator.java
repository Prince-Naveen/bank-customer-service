package com.naveen.bank.customer.validation;

import com.naveen.bank.customer.constants.CustomerConstants;
import com.naveen.bank.customer.dto.request.CreateCustomerRequest;
import com.naveen.bank.customer.entity.Customer;
import com.naveen.bank.customer.exception.CustomerAlreadyExistsException;
import com.naveen.bank.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerValidator {

    private final CustomerRepository customerRepository;

    /**
     * Validate Customer Creation
     */
    public void validateCreateCustomer(CreateCustomerRequest request) {

        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new CustomerAlreadyExistsException(
                    CustomerConstants.EMAIL_ALREADY_EXISTS);
        }

        if (customerRepository.existsByMobile(request.getMobile())) {
            throw new CustomerAlreadyExistsException(
                    CustomerConstants.MOBILE_ALREADY_EXISTS);
        }

        if (customerRepository.existsByPanNumber(request.getPanNumber())) {
            throw new CustomerAlreadyExistsException(
                    CustomerConstants.PAN_ALREADY_EXISTS);
        }

        if (customerRepository.existsByAadhaarNumber(request.getAadhaarNumber())) {
            throw new CustomerAlreadyExistsException(
                    CustomerConstants.AADHAAR_ALREADY_EXISTS);
        }
    }

    /**
     * Validate Existing Customer
     */
    public void validateCustomer(Customer customer) {

        if (customer == null) {
            throw new CustomerAlreadyExistsException(
                    CustomerConstants.CUSTOMER_NOT_FOUND);
        }
    }

}