package com.example.persistence_strategy.service;

import com.example.persistence_strategy.dto.request.CustomerRequest;
import com.example.persistence_strategy.entity.Customer;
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

    public Customer saveCustomer(CustomerRequest customerRequest){
        Customer customer = customerMapper.toCustomer(customerRequest);
        System.out.println(customer);
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }
}
