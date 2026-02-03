package com.example.persistence_strategy.service;

import com.example.persistence_strategy.dto.request.CustomerRequest;
import com.example.persistence_strategy.dto.response.CustomerResponse;
import com.example.persistence_strategy.entity.Customer;
import com.example.persistence_strategy.mapper.AddressMapper;
import com.example.persistence_strategy.mapper.CustomerMapper;
import com.example.persistence_strategy.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final AddressMapper addressMapper;

    public CustomerResponse saveCustomer(CustomerRequest customerRequest){

        Customer customer = customerMapper.toCustomer(customerRequest);
        customer.getAddress().setCustomer(customer);

        return customerMapper.toCustomerResponse(customerRepository.save(customer));
    }

    public List<CustomerResponse> getAllCustomers(){
        return customerMapper.toCustomersResponse(customerRepository.findAll());
    }
}
