package com.bookingcar.identityservice.mapper;

import com.bookingcar.dto.request.identity.CustomerUpdateRequest;
import com.bookingcar.dto.response.identity.CustomerResponse;
import com.bookingcar.identityservice.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(source = "user.role.role", target = "user.role")
    CustomerResponse toCustomerResponse(Customer customer);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateCustomerRequest(CustomerUpdateRequest request, @MappingTarget Customer customer);

    List<CustomerResponse> toCustomerResponseList(List<Customer> customers);
}
