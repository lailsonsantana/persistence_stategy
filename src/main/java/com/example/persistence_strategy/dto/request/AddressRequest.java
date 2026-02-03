package com.example.persistence_strategy.dto.request;

import com.example.persistence_strategy.dto.response.CustomerResponse;

public record AddressRequest(String city, String street) {
}
