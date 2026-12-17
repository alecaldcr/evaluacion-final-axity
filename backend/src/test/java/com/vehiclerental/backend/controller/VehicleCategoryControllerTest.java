
package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.VehicleCategoryRequestDTO;
import com.vehiclerental.backend.dto.VehicleCategoryResponseDTO;
import com.vehiclerental.backend.security.JwtAuthenticationFilter;
import com.vehiclerental.backend.service.VehicleCategoryService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VehicleCategoryController.class)
@AutoConfigureMockMvc(addFilters = false)
class VehicleCategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VehicleCategoryService vehicleCategoryService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    // GET /api/categories
    @Test
    void shouldFindAllVehicleCategories() throws Exception {

        VehicleCategoryResponseDTO responseDTO =
                new VehicleCategoryResponseDTO();

        responseDTO.setId(1);
        responseDTO.setNombre("SUV");

        when(vehicleCategoryService.getAllVehicleCategories())
                .thenReturn(List.of(responseDTO));

        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].nombre").value("SUV"));

        verify(vehicleCategoryService).getAllVehicleCategories();
    }

    // POST /api/categories
    @Test
    void shouldCreateVehicleCategory() throws Exception {

        VehicleCategoryResponseDTO responseDTO =
                new VehicleCategoryResponseDTO();

        responseDTO.setId(1);
        responseDTO.setNombre("SUV");

        when(vehicleCategoryService.save(
                any(VehicleCategoryRequestDTO.class)))
                .thenReturn(responseDTO);

        mockMvc.perform(post("/api/categories")
                        .contentType("application/json")
                        .content("""
                        {
                            "nombre": "SUV"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("SUV"));

        verify(vehicleCategoryService).save(
                any(VehicleCategoryRequestDTO.class));
    }
}
