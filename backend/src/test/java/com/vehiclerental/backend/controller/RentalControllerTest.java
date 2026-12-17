
package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.RentalRequestDTO;
import com.vehiclerental.backend.dto.RentalResponseDTO;
import com.vehiclerental.backend.security.JwtAuthenticationFilter;
import com.vehiclerental.backend.service.RentalService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RentalController.class)
@AutoConfigureMockMvc(addFilters = false)
class RentalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RentalService rentalService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    // GET /api/rentals/{id}
    @Test
    void shouldFindRentalById() throws Exception {

        RentalResponseDTO responseDTO = new RentalResponseDTO();
        responseDTO.setId(1);
        responseDTO.setIdCliente(1);
        responseDTO.setIdVehiculo(1);
        responseDTO.setIdEmpleado(1);
        responseDTO.setFechaInicio(LocalDate.of(2026, 12, 17));
        responseDTO.setFechaDevolucion(null);
        responseDTO.setTarifa(new BigDecimal("850.00"));
        responseDTO.setEstado("ACTIVA");

        when(rentalService.findById(1))
                .thenReturn(responseDTO);

        mockMvc.perform(get("/api/rentals/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.idCliente").value(1))
                .andExpect(jsonPath("$.idVehiculo").value(1))
                .andExpect(jsonPath("$.idEmpleado").value(1))
                .andExpect(jsonPath("$.fechaInicio").value("2026-12-17"))
                .andExpect(jsonPath("$.fechaDevolucion").isEmpty())
                .andExpect(jsonPath("$.tarifa").value(850.00))
                .andExpect(jsonPath("$.estado").value("ACTIVA"));

        verify(rentalService).findById(1);
    }

    // POST /api/rentals
    @Test
    void shouldCreateRental() throws Exception {

        RentalResponseDTO responseDTO = new RentalResponseDTO();
        responseDTO.setId(1);
        responseDTO.setIdCliente(1);
        responseDTO.setIdVehiculo(1);
        responseDTO.setIdEmpleado(1);
        responseDTO.setFechaInicio(LocalDate.of(2026, 12, 17));
        responseDTO.setFechaDevolucion(null);
        responseDTO.setTarifa(new BigDecimal("850.00"));
        responseDTO.setEstado("ACTIVA");

        when(rentalService.save(any(RentalRequestDTO.class)))
                .thenReturn(responseDTO);

        mockMvc.perform(post("/api/rentals")
                        .contentType("application/json")
                        .content("""
                        {
                            "idCliente": 1,
                            "idVehiculo": 1,
                            "idEmpleado": 1,
                            "fechaInicio": "2026-12-17"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.idCliente").value(1))
                .andExpect(jsonPath("$.idVehiculo").value(1))
                .andExpect(jsonPath("$.idEmpleado").value(1))
                .andExpect(jsonPath("$.fechaInicio").value("2026-12-17"))
                .andExpect(jsonPath("$.tarifa").value(850.00))
                .andExpect(jsonPath("$.estado").value("ACTIVA"));

        verify(rentalService).save(any(RentalRequestDTO.class));
    }
}
