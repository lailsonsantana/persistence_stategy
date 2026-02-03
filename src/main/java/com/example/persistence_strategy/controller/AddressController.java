package com.example.persistence_strategy.controller;

import com.example.persistence_strategy.dto.request.AddressRequest;
import com.example.persistence_strategy.dto.response.AddressResponse;
import com.example.persistence_strategy.dto.response.CustomerResponse;
import com.example.persistence_strategy.service.AddressService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService addressService;

    @GetMapping
    public ResponseEntity<List<AddressResponse>> getAll(){
        return ResponseEntity.ok(addressService.getAllAddresses());
    }

}
