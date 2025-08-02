package com.nommm.mbapi.service;

import com.nommm.mbapi.dto.CreateCustomerRequest;
import com.nommm.mbapi.dto.CustomerResponse;
import com.nommm.mbapi.dto.UpdateCustomerRequest;

import java.util.List;

public interface CustomerService {

    void disableByPhoneNumber(String phoneNumber);

    List<CustomerResponse> findAll();

    CustomerResponse findByPhoneNumber(String phoneNumber);

    CustomerResponse createNew(CreateCustomerRequest createCustomerRequest);

    CustomerResponse updateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest);

    void deleteByPhoneNumber(String phoneNumber);
}
