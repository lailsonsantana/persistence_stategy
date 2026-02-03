package com.example.persistence_strategy.repository;

import com.example.persistence_strategy.entity.Address;
import com.example.persistence_strategy.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {


}
