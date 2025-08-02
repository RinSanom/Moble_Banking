package com.nommm.mbapi.service;

import com.nommm.mbapi.dto.AccountResponse;
import com.nommm.mbapi.dto.CreateAccountRequest;
import com.nommm.mbapi.dto.UpdateAccountRequest;

import java.util.List;

public interface AccountService {


    AccountResponse createAccount(CreateAccountRequest createAccountRequest);

    List<AccountResponse> findAll();

    AccountResponse findByActNo(String actNo);

    List<AccountResponse> findByCustId(Integer custId);

    AccountResponse updateByActNo(String actNo, UpdateAccountRequest updateAccountRequest);

    void deleteByActNo(String actNo);

    void disableByActNo(String actNo);
}
