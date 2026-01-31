package com.example.persistence_strategy.controller;

import com.example.persistence_strategy.dto.request.CustomerRequest;
import com.example.persistence_strategy.entity.Customer;
import com.example.persistence_strategy.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public Customer save(@RequestBody CustomerRequest customerRequest){
        return customerService.saveCustomer(customerRequest);
    }

    @GetMapping
    public List<Customer> getAll(){
        return customerService.getAllCustomers();
    }

}
