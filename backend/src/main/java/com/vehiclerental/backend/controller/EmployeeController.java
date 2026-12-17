package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.EmployeeRequestDTO;
import com.vehiclerental.backend.dto.EmployeeResponseDTO;
import com.vehiclerental.backend.service.EmployeeService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // POST /api/employees
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponseDTO save(
            @RequestBody EmployeeRequestDTO requestDTO) {

        return employeeService.save(requestDTO);
    }

    // GET /api/employees/{id}
    @GetMapping("/{id}")
    public EmployeeResponseDTO findById(@PathVariable Integer id) {

        return employeeService.findById(id);
    }

    // DELETE /api/employees/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {

        employeeService.delete(id);
    }
}