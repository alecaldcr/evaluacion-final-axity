package com.vehiclerental.backend.service;

import com.vehiclerental.backend.dto.CustomerRequestDTO;
import com.vehiclerental.backend.dto.CustomerResponseDTO;
import com.vehiclerental.backend.entity.Customer;
import com.vehiclerental.backend.exception.ResourceNotFoundException;
import com.vehiclerental.backend.repository.CustomerRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Registrar cliente
    public CustomerResponseDTO saveCustomer(CustomerRequestDTO requestDTO) {

        Customer customer = new Customer();

        customer.setNombre(requestDTO.getNombre());
        customer.setFechaNacimiento(requestDTO.getFechaNacimiento());
        customer.setTelefono(requestDTO.getTelefono());

        Customer savedCustomer = customerRepository.save(customer);

        return convertToDTO(savedCustomer);
    }

    // Buscar todos los clientes
    public List<CustomerResponseDTO> findAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Buscar cliente por ID
    public CustomerResponseDTO findCustomerById(Integer id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente no encontrado con el: " + id
                ));

        return convertToDTO(customer);
    }

    // Convertir Entity a ResponseDTO
    private CustomerResponseDTO convertToDTO(Customer customer) {

        CustomerResponseDTO responseDTO = new CustomerResponseDTO();

        responseDTO.setId(customer.getId());
        responseDTO.setNombre(customer.getNombre());
        responseDTO.setFechaNacimiento(customer.getFechaNacimiento());
        responseDTO.setTelefono(customer.getTelefono());

        return responseDTO;
    }
}