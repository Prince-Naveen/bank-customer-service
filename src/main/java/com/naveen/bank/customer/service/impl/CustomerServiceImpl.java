package com.naveen.bank.customer.service.impl;

import com.naveen.bank.customer.constants.CustomerConstants;
import com.naveen.bank.customer.dto.request.CreateCustomerRequest;
import com.naveen.bank.customer.dto.request.UpdateCustomerRequest;
import com.naveen.bank.customer.dto.response.CustomerResponse;
import com.naveen.bank.customer.entity.Customer;
import com.naveen.bank.customer.exception.CustomerNotFoundException;
import com.naveen.bank.customer.mapper.CustomerMapper;
import com.naveen.bank.customer.producer.CustomerCreatedEvent;
import com.naveen.bank.customer.producer.CustomerDeletedEvent;
import com.naveen.bank.customer.producer.CustomerEventProducer;
import com.naveen.bank.customer.producer.CustomerUpdatedEvent;
import com.naveen.bank.customer.repository.CustomerRepository;
import com.naveen.bank.customer.service.CustomerService;
import com.naveen.bank.customer.util.CustomerUtil;
import com.naveen.bank.customer.validation.CustomerValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final CustomerValidator customerValidator;
    private final CustomerEventProducer customerEventProducer;

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {

        log.info("Creating Customer : {}", request.getEmail());

        customerValidator.validateCreateCustomer(request);

        Customer customer = customerMapper.toEntity(request);

        customer.setCustomerId(CustomerUtil.generateCustomerId());

        Customer savedCustomer = customerRepository.save(customer);

        CustomerCreatedEvent event = CustomerCreatedEvent.builder()
                .customerId(savedCustomer.getId())
                .customerNumber(savedCustomer.getCustomerId())
                .firstName(savedCustomer.getFirstName())
                .lastName(savedCustomer.getLastName())
                .email(savedCustomer.getEmail())
                .mobile(savedCustomer.getMobile())
                .createdAt(LocalDateTime.now())
                .build();

        customerEventProducer.publishCustomerCreated(event);

        log.info("Customer Created Successfully");

        return customerMapper.toResponse(savedCustomer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getCustomerById(UUID id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                CustomerConstants.CUSTOMER_NOT_FOUND));

        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getCustomerByCustomerId(String customerId) {

        Customer customer = customerRepository.findByCustomerId(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                CustomerConstants.CUSTOMER_NOT_FOUND));

        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getCustomerByEmail(String email) {

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                CustomerConstants.CUSTOMER_NOT_FOUND));

        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getCustomerByMobile(String mobile) {

        Customer customer = customerRepository.findByMobile(mobile)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                CustomerConstants.CUSTOMER_NOT_FOUND));

        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    public CustomerResponse updateCustomer(UUID id,
                                           UpdateCustomerRequest request) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                CustomerConstants.CUSTOMER_NOT_FOUND));

        customerMapper.updateCustomerFromRequest(request, customer);

        Customer updatedCustomer = customerRepository.save(customer);

        CustomerUpdatedEvent event = CustomerUpdatedEvent.builder()
                .customerId(updatedCustomer.getId())
                .customerNumber(updatedCustomer.getCustomerId())
                .email(updatedCustomer.getEmail())
                .mobile(updatedCustomer.getMobile())
                .updatedAt(LocalDateTime.now())
                .build();

        customerEventProducer.publishCustomerUpdated(event);

        return customerMapper.toResponse(updatedCustomer);
    }

    @Override
    public void deleteCustomer(UUID id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                CustomerConstants.CUSTOMER_NOT_FOUND));

        customerRepository.delete(customer);

        CustomerDeletedEvent event = CustomerDeletedEvent.builder()
                .customerId(customer.getId())
                .customerNumber(customer.getCustomerId())
                .deletedAt(LocalDateTime.now())
                .build();

        customerEventProducer.publishCustomerDeleted(event);

        log.info("Customer Deleted Successfully");
    }

}