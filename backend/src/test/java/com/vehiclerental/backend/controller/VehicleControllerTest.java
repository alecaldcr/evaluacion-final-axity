
package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.VehicleRequestDTO;
import com.vehiclerental.backend.dto.VehicleResponseDTO;
import com.vehiclerental.backend.security.JwtAuthenticationFilter;
import com.vehiclerental.backend.service.VehicleService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VehicleController.class)
@AutoConfigureMockMvc(addFilters = false)
class VehicleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VehicleService vehicleService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    // GET /api/vehicles/{id}
    @Test
    void shouldFindVehicleById() throws Exception {

        VehicleResponseDTO responseDTO = new VehicleResponseDTO();
        responseDTO.setId(1);
        responseDTO.setMarca("Toyota");
        responseDTO.setModelo("Corolla");
        responseDTO.setIdCategoria(2);

        when(vehicleService.findById(1))
                .thenReturn(responseDTO);

        mockMvc.perform(get("/api/vehicles/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.marca").value("Toyota"))
                .andExpect(jsonPath("$.modelo").value("Corolla"))
                .andExpect(jsonPath("$.idCategoria").value(2));

        verify(vehicleService).findById(1);
    }

    // POST /api/vehicles
    @Test
    void shouldCreateVehicle() throws Exception {

        VehicleResponseDTO responseDTO = new VehicleResponseDTO();
        responseDTO.setId(1);
        responseDTO.setMarca("Toyota");
        responseDTO.setModelo("Corolla");
        responseDTO.setIdCategoria(2);

        when(vehicleService.save(any(VehicleRequestDTO.class)))
                .thenReturn(responseDTO);

        mockMvc.perform(post("/api/vehicles")
                        .contentType("application/json")
                        .content("""
                        {
                            "marca": "Toyota",
                            "modelo": "Corolla",
                            "idCategoria": 2
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.marca").value("Toyota"))
                .andExpect(jsonPath("$.modelo").value("Corolla"))
                .andExpect(jsonPath("$.idCategoria").value(2));

        verify(vehicleService).save(any(VehicleRequestDTO.class));
    }
}
