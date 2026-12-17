
package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.CustomerRequestDTO;
import com.vehiclerental.backend.dto.CustomerResponseDTO;
import com.vehiclerental.backend.service.CustomerService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.vehiclerental.backend.security.JwtAuthenticationFilter;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CustomerController.class)
@AutoConfigureMockMvc(addFilters = false)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerService customerService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void shouldCreateCustomer() throws Exception {

        CustomerResponseDTO responseDTO = new CustomerResponseDTO();
        responseDTO.setId(1);
        responseDTO.setNombre("Juan Perez");
        responseDTO.setFechaNacimiento(LocalDate.of(1995, 6, 15));
        responseDTO.setTelefono("5512345678");

        when(customerService.saveCustomer(any(CustomerRequestDTO.class)))
                .thenReturn(responseDTO);

        mockMvc.perform(post("/api/customers")
                        .contentType("application/json")
                        .content("""
                        {
                            "nombre": "Juan Perez",
                            "fechaNacimiento": "1995-06-15",
                            "telefono": "5512345678"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Juan Perez"))
                .andExpect(jsonPath("$.telefono").value("5512345678"));

        verify(customerService).saveCustomer(any(CustomerRequestDTO.class));
    }

    @Test
    void shouldFindAllCustomers() throws Exception {

        CustomerResponseDTO responseDTO = new CustomerResponseDTO();
        responseDTO.setId(1);
        responseDTO.setNombre("Juan Perez");
        responseDTO.setFechaNacimiento(LocalDate.of(1995, 6, 15));
        responseDTO.setTelefono("5512345678");

        when(customerService.findAllCustomers())
                .thenReturn(List.of(responseDTO));

        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Juan Perez"))
                .andExpect(jsonPath("$[0].telefono").value("5512345678"));

        verify(customerService).findAllCustomers();
    }
}