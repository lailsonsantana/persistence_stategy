package com.example.persistence_strategy.mapper;

import com.example.persistence_strategy.dto.request.CustomerRequest;
import com.example.persistence_strategy.dto.response.CustomerResponse;
import com.example.persistence_strategy.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CustomerMapper {

    Customer toCustomer(CustomerRequest customerRequest);

    CustomerResponse toCustomerResponse(Customer customer);

    List<CustomerResponse> toCustomersResponse(List<Customer> customers);

}
