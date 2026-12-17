package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.entity.Customer;
import com.vehiclerental.backend.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    // Servicio encargado de gestionar operaciones de clientess
    private final CustomerService customerService;

    // Inyección de dependencias por constructor
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Endpoint 1: POST /api/customers
    // Registra nuevo cliente
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Devuelve el código HTTP 201
    public Customer saveCustomer(@RequestBody Customer customer) {
        // Recibe JSON, lo convierte a Customer  y lo envía al servicio
        System.out.println("===================" + customer.getFechaNacimiento() + "==============");
        return customerService.saveCustomer(customer);
    }

    // Endpoint 2: GET /api/customers/{id}
    // Busca un cliente por su identificador
    @GetMapping("/{id}")
    public Customer findCustomerById(@PathVariable Integer id) {
        // Obtiene el ID de la URL y solicita la búsqueda al servicio
        return customerService.findCustomerById(id);
    }
}
