package com.nommm.mbapi.mapper;

import com.nommm.mbapi.domain.Account;
import com.nommm.mbapi.dto.AccountResponse;
import com.nommm.mbapi.dto.CreateAccountRequest;
import com.nommm.mbapi.dto.UpdateAccountRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(source = "customer.id", target = "custId")
    @Mapping(source = "actType.id", target = "actTypeId")
    AccountResponse fromAccount(Account account);

    Account toAccount(CreateAccountRequest createAccountRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Account account);
}
