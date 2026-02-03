package com.example.persistence_strategy.service;


import com.example.persistence_strategy.dto.response.AddressResponse;

import com.example.persistence_strategy.entity.Address;
import com.example.persistence_strategy.mapper.AddressMapper;
import com.example.persistence_strategy.mapper.CustomerMapper;
import com.example.persistence_strategy.repository.AddressRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AddressService {

    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    public List<AddressResponse> getAllAddresses(){
        List<Address> address = addressRepository.findAll();
        return addressMapper.toAddressesResponse(address);
    }

}
