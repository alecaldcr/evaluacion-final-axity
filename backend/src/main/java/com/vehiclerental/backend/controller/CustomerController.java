package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.CustomerRequestDTO;
import com.vehiclerental.backend.dto.CustomerResponseDTO;
import com.vehiclerental.backend.service.CustomerService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // POST /api/customers
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponseDTO saveCustomer(
            @RequestBody CustomerRequestDTO requestDTO) {

        return customerService.saveCustomer(requestDTO);
    }

    // GET /api/customers
    @GetMapping
    public List<CustomerResponseDTO> findAllCustomers() {
        return customerService.findAllCustomers();
    }

    // GET /api/customers/{id}
    @GetMapping("/{id}")
    public CustomerResponseDTO findCustomerById(@PathVariable Integer id) {

        return customerService.findCustomerById(id);
    }
}