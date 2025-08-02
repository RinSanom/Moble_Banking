package com.nommm.mbapi.service.impl;

import com.nommm.mbapi.domain.Customer;
import com.nommm.mbapi.dto.CreateCustomerRequest;
import com.nommm.mbapi.dto.CustomerResponse;
import com.nommm.mbapi.dto.UpdateCustomerRequest;
import com.nommm.mbapi.mapper.CustomerMapper;
import com.nommm.mbapi.repository.CustomerRepository;
import com.nommm.mbapi.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Transactional
    @Override
    public void disableByPhoneNumber(String phoneNumber) {
        if(!customerRepository.existsByPhoneNumber(phoneNumber)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Customer with phone number '%s' not found", phoneNumber));
        }
        customerRepository.disableByPhoneNumber(phoneNumber);
    }

    @Override
    public List<CustomerResponse> findAll() {

        List<Customer> customers = customerRepository.findAll();

       return customers
               .stream()
               .map(customerMapper::fromCustomer)
               .toList();
    }


    @Override
    public CustomerResponse findByPhoneNumber(String phoneNumber) {
        return customerRepository.findByPhoneNumber(phoneNumber)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Customer with phone number '%s' not found", phoneNumber)));
    }

    @Override
    public CustomerResponse createNew(CreateCustomerRequest createCustomerRequest) {

        if (customerRepository.existsByEmail(createCustomerRequest.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists!");
        }

        if (customerRepository.existsByPhoneNumber(createCustomerRequest.phoneNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists!");
        }

        Customer customer = customerMapper.toCustomer(createCustomerRequest);
        customer.setIsDeleted(false);
        customer.setAccounts(new ArrayList<>());

        log.info("Customer before save: {}", customer.getId());

        customerRepository.save(customer);

        log.info("Customer after save: {}", customer.getId());

        return customerMapper.fromCustomer(customer);
    }

    @Override
    public CustomerResponse updateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest) {

        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                String.format("Customer with phone number '%s' not found", phoneNumber)
                        ));

        customerMapper.toCustomerPartially(updateCustomerRequest, customer);

        customer = customerRepository.save(customer);

        return customerMapper.fromCustomer(customer);
    }

    @Override
    public void deleteByPhoneNumber(String phoneNumber) {

        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                String.format("Customer with phone number '%s' not found", phoneNumber)
                        ));

       customerRepository.delete(customer);
    }


}
