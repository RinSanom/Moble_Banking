package com.nommm.mbapi.mapper;

import com.nommm.mbapi.domain.Customer;
import com.nommm.mbapi.dto.CreateCustomerRequest;
import com.nommm.mbapi.dto.CustomerResponse;
import com.nommm.mbapi.dto.UpdateCustomerRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    // DTO -> Domain Model
    // Domain Model -> DTO
    // return type is converted | target data
    // parameter is source data

    CustomerResponse fromCustomer(Customer customer);

    Customer toCustomer(CreateCustomerRequest createCustomerRequest);

    // Partially update
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toCustomerPartially(UpdateCustomerRequest updateCustomerRequest, @MappingTarget Customer customer);
}
