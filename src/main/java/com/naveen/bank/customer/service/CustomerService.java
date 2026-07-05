package com.naveen.bank.customer.service;

import com.naveen.bank.customer.dto.request.CreateCustomerRequest;
import com.naveen.bank.customer.dto.request.UpdateCustomerRequest;
import com.naveen.bank.customer.dto.response.CustomerResponse;

import java.util.List;
import java.util.UUID;

public interface CustomerService {

    CustomerResponse createCustomer(CreateCustomerRequest request);

    CustomerResponse getCustomerById(UUID id);

    CustomerResponse getCustomerByCustomerId(String customerId);

    CustomerResponse getCustomerByEmail(String email);

    CustomerResponse getCustomerByMobile(String mobile);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(UUID id,
                                    UpdateCustomerRequest request);

    void deleteCustomer(UUID id);

}