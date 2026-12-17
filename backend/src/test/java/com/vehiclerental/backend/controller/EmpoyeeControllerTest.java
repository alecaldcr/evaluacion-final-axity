
package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.EmployeeRequestDTO;
import com.vehiclerental.backend.dto.EmployeeResponseDTO;
import com.vehiclerental.backend.security.JwtAuthenticationFilter;
import com.vehiclerental.backend.service.EmployeeService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
@AutoConfigureMockMvc(addFilters = false)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void shouldCreateEmployee() throws Exception {

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();
        responseDTO.setId(1);
        responseDTO.setNumeroEmpleado("EMP001");
        responseDTO.setNombreCompleto("Carlos Ramirez");
        responseDTO.setFechaNacimiento(LocalDate.of(1995, 6, 15));
        responseDTO.setTelefono("5512345678");
        responseDTO.setUsuario("carlos");

        when(employeeService.save(any(EmployeeRequestDTO.class)))
                .thenReturn(responseDTO);

        mockMvc.perform(post("/api/employees")
                        .contentType("application/json")
                        .content("""
                        {
                            "numeroEmpleado": "EMP001",
                            "nombreCompleto": "Carlos Ramirez",
                            "fechaNacimiento": "1995-06-15",
                            "telefono": "5512345678",
                            "usuario": "carlos",
                            "contrasenia": "Password123"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.numeroEmpleado").value("EMP001"))
                .andExpect(jsonPath("$.nombreCompleto").value("Carlos Ramirez"))
                .andExpect(jsonPath("$.usuario").value("carlos"));

        verify(employeeService).save(any(EmployeeRequestDTO.class));
    }

    @Test
    void shouldFindEmployeeById() throws Exception {

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();
        responseDTO.setId(1);
        responseDTO.setNumeroEmpleado("EMP001");
        responseDTO.setNombreCompleto("Carlos Ramirez");
        responseDTO.setFechaNacimiento(LocalDate.of(1995, 6, 15));
        responseDTO.setTelefono("5512345678");
        responseDTO.setUsuario("carlos");

        when(employeeService.findById(1))
                .thenReturn(responseDTO);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.numeroEmpleado").value("EMP001"))
                .andExpect(jsonPath("$.nombreCompleto").value("Carlos Ramirez"))
                .andExpect(jsonPath("$.usuario").value("carlos"));

        verify(employeeService).findById(1);
    }
}

