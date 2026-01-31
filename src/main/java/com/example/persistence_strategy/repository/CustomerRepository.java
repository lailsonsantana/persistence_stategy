package com.example.persistence_strategy.repository;

import com.example.persistence_strategy.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
