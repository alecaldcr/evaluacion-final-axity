package com.vehiclerental.backend.service;

import com.vehiclerental.backend.dto.EmployeeRequestDTO;
import com.vehiclerental.backend.dto.EmployeeResponseDTO;
import com.vehiclerental.backend.entity.Employee;
import com.vehiclerental.backend.exception.ResourceNotFoundException;
import com.vehiclerental.backend.repository.EmployeeRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            PasswordEncoder passwordEncoder) {

        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Registrar empleado
    public EmployeeResponseDTO save(EmployeeRequestDTO requestDTO) {

        Employee employee = new Employee();

        employee.setNumeroEmpleado(requestDTO.getNumeroEmpleado());
        employee.setNombreCompleto(requestDTO.getNombreCompleto());
        employee.setFechaNacimiento(requestDTO.getFechaNacimiento());
        employee.setTelefono(requestDTO.getTelefono());
        employee.setUsuario(requestDTO.getUsuario());

        employee.setContrasenia(
                passwordEncoder.encode(requestDTO.getContrasenia())
        );

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToDTO(savedEmployee);
    }

    // Buscar empleado por ID
    public EmployeeResponseDTO findById(Integer id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Empleado no encontrado con el id: " + id
                ));

        return convertToDTO(employee);
    }

    // Eliminar empleado
    public void delete(Integer id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Empleado no encontrado con el id: " + id
                ));

        employeeRepository.delete(employee);
    }

    // Convertir Entity a DTO
    private EmployeeResponseDTO convertToDTO(Employee employee) {

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        responseDTO.setId(employee.getId());
        responseDTO.setNumeroEmpleado(employee.getNumeroEmpleado());
        responseDTO.setNombreCompleto(employee.getNombreCompleto());
        responseDTO.setFechaNacimiento(employee.getFechaNacimiento());
        responseDTO.setTelefono(employee.getTelefono());
        responseDTO.setUsuario(employee.getUsuario());

        return responseDTO;
    }
}
