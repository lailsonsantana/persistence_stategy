package com.example.persistence_strategy.mapper;

import com.example.persistence_strategy.dto.request.AddressRequest;
import com.example.persistence_strategy.dto.response.AddressResponse;
import com.example.persistence_strategy.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AddressMapper {


    Address toAddress(AddressRequest addressRequest);

    //@Mapping(source = "customer.name", target = "customerName")
    AddressResponse toAddressResponse(Address address);

    List<AddressResponse> toAddressesResponse(List<Address> addresses);


}
