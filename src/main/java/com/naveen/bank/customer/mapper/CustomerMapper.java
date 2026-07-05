package com.naveen.bank.customer.mapper;

import com.naveen.bank.customer.dto.request.CreateCustomerRequest;
import com.naveen.bank.customer.dto.request.UpdateCustomerRequest;
import com.naveen.bank.customer.dto.response.CustomerResponse;
import com.naveen.bank.customer.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    /**
     * Request DTO -> Entity
     */
    Customer toEntity(CreateCustomerRequest request);

    /**
     * Entity -> Response DTO
     */
    CustomerResponse toResponse(Customer customer);

    /**
     * Update Request -> Existing Entity
     */
    void updateCustomerFromRequest(
            UpdateCustomerRequest request,
            @MappingTarget Customer customer);

}