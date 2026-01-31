package com.example.persistence_strategy.mapper;

import com.example.persistence_strategy.dto.request.AddressRequest;
import com.example.persistence_strategy.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AddressMapper {

    Address toAddress(AddressRequest addressRequest);

}
