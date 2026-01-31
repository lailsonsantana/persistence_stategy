package com.example.persistence_strategy.mapper;

import com.example.persistence_strategy.dto.request.AddressRequest;
import com.example.persistence_strategy.dto.request.CustomerRequest;
import com.example.persistence_strategy.entity.Address;
import com.example.persistence_strategy.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CustomerMapper {

    Customer toCustomer(CustomerRequest customerRequest);

}
